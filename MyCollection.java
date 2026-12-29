package collections;

/** Root interface; extends Iterable so every collection works in a for-each loop. */
public interface MyCollection<E> extends Iterable<E> {
    boolean add(E e);
    boolean remove(Object o);
    int size();
    void clear();

    default boolean isEmpty() { return size() == 0; }

    default boolean contains(Object o) {
        for (E e : this) if (java.util.Objects.equals(e, o)) return true;
        return false;
    }

    /** Text such as [a, b, c]. Classes call this from toString(). */
    default String asString() {
        java.util.StringJoiner j = new java.util.StringJoiner(", ", "[", "]");
        for (E e : this) j.add(String.valueOf(e));
        return j.toString();
    }
}
