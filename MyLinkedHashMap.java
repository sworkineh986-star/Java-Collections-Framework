package collections;

/** HashMap that also remembers insertion order. */
public class MyLinkedHashMap<K, V> extends MyHashMap<K, V> {
    private Entry<K, V> first, last;

    @Override void added(Entry<K, V> e) {
        e.before = last;
        if (last == null) first = e; else last.after = e;
        last = e;
    }

    @Override void removed(Entry<K, V> e) {
        if (e.before == null) first = e.after; else e.before.after = e.after;
        if (e.after == null) last = e.before; else e.after.before = e.before;
    }

    @Override public void clear() { super.clear(); first = last = null; }

    @Override public MyList<K> keys() {
        MyList<K> list = new MyArrayList<>();
        for (Entry<K, V> e = first; e != null; e = e.after) list.add(e.key);
        return list;
    }
}
