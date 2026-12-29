package collections;

/** Double-ended queue: insert and remove at both ends. */
public interface MyDeque<E> extends MyQueue<E> {
    void addFirst(E e);
    void addLast(E e);
    E pollFirst();
    E pollLast();
    E peekFirst();
    E peekLast();
}
