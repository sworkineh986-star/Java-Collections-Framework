package collections;

/** Key to value pairs with unique keys. Map does NOT extend Collection. */
public interface MyMap<K, V> {
    V put(K key, V value);      // returns the old value, or null
    V get(Object key);
    V remove(Object key);
    boolean containsKey(Object key);
    int size();
    void clear();
    MyList<K> keys();

    default boolean isEmpty() { return size() == 0; }

    default V getOrDefault(Object key, V fallback) {
        return containsKey(key) ? get(key) : fallback;
    }

    default String asString() {
        java.util.StringJoiner j = new java.util.StringJoiner(", ", "{", "}");
        for (K k : keys()) j.add(k + "=" + get(k));
        return j.toString();
    }
}
