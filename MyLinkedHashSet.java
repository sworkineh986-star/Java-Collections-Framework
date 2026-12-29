package collections;

/** HashSet that iterates in insertion order. */
public class MyLinkedHashSet<E> extends MyHashSet<E> {
    public MyLinkedHashSet() { super(new MyLinkedHashMap<>()); }
}
