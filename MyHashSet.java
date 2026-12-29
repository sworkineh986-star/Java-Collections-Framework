package collections;

/** A set stored as the keys of a hash map. */
public class MyHashSet<E> implements MySet<E> {
    private final MyMap<E, Boolean> map;

    public MyHashSet() { this(new MyHashMap<>()); }
    MyHashSet(MyMap<E, Boolean> map) { this.map = map; }

    @Override public boolean add(E e) { return map.put(e, true) == null; }
    @Override public boolean remove(Object o) { return map.remove(o) != null; }
    @Override public boolean contains(Object o) { return map.containsKey(o); }
    @Override public int size() { return map.size(); }
    @Override public void clear() { map.clear(); }
    @Override public java.util.Iterator<E> iterator() { return map.keys().iterator(); }
    @Override public String toString() { return asString(); }
}
