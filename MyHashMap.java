package collections;

import java.util.Objects;

/** Hash table with separate chaining. Average O(1). No guaranteed order. */
public class MyHashMap<K, V> implements MyMap<K, V> {
    static class Entry<K, V> {
        final K key;
        V value;
        Entry<K, V> next;                 // next entry in the same bucket
        Entry<K, V> before, after;        // insertion order, used by MyLinkedHashMap
        Entry(K key, V value) { this.key = key; this.value = value; }
    }

    @SuppressWarnings("unchecked")
    private Entry<K, V>[] table = (Entry<K, V>[]) new Entry[16];
    private int size;

    private static int bucket(Object key, int length) {
        int h = Objects.hashCode(key);
        return (h ^ (h >>> 16)) & (length - 1);
    }

    private Entry<K, V> find(Object key) {
        for (Entry<K, V> e = table[bucket(key, table.length)]; e != null; e = e.next)
            if (Objects.equals(e.key, key)) return e;
        return null;
    }

    @Override public V put(K key, V value) {
        Entry<K, V> e = find(key);
        if (e != null) {
            V old = e.value;
            e.value = value;
            return old;
        }
        if (size >= table.length * 3 / 4) resize();
        e = new Entry<>(key, value);
        int i = bucket(key, table.length);
        e.next = table[i];
        table[i] = e;
        size++;
        added(e);
        return null;
    }

    @SuppressWarnings("unchecked")
    private void resize() {
        Entry<K, V>[] bigger = (Entry<K, V>[]) new Entry[table.length * 2];
        for (Entry<K, V> e : table) {
            while (e != null) {
                Entry<K, V> next = e.next;
                int i = bucket(e.key, bigger.length);
                e.next = bigger[i];
                bigger[i] = e;
                e = next;
            }
        }
        table = bigger;
    }

    @Override public V remove(Object key) {
        int i = bucket(key, table.length);
        Entry<K, V> prev = null;
        for (Entry<K, V> e = table[i]; e != null; prev = e, e = e.next) {
            if (Objects.equals(e.key, key)) {
                if (prev == null) table[i] = e.next; else prev.next = e.next;
                size--;
                removed(e);
                return e.value;
            }
        }
        return null;
    }

    /** Hooks overridden by MyLinkedHashMap. */
    void added(Entry<K, V> e) { }
    void removed(Entry<K, V> e) { }

    @Override public V get(Object key) {
        Entry<K, V> e = find(key);
        return e == null ? null : e.value;
    }
    @Override public boolean containsKey(Object key) { return find(key) != null; }
    @Override public int size() { return size; }

    @SuppressWarnings("unchecked")
    @Override public void clear() {
        table = (Entry<K, V>[]) new Entry[16];
        size = 0;
    }

    @Override public MyList<K> keys() {
        MyList<K> list = new MyArrayList<>();
        for (Entry<K, V> first : table)
            for (Entry<K, V> e = first; e != null; e = e.next) list.add(e.key);
        return list;
    }

    @Override public String toString() { return asString(); }
}
