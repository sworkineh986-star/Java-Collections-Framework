package collections;

/** A set kept in sorted order, backed by MyTreeMap. */
public class MyTreeSet<E extends Comparable<? super E>> implements MySortedSet<E> {
    private final MyTreeMap<E, Boolean> map = new MyTreeMap<>();

    @Override public boolean add(E e) { return map.put(e, true) == null; }
    @Override public boolean remove(Object o) { return map.remove(o) != null; }
    @Override public boolean contains(Object o) { return map.containsKey(o); }
    @Override public E first() { return map.firstKey(); }
    @Override public E last() { return map.lastKey(); }
    @Override public int size() { return map.size(); }
    @Override public void clear() { map.clear(); }
    @Override public java.util.Iterator<E> iterator() { return map.keys().iterator(); }
    @Override public String toString() { return asString(); }
}
