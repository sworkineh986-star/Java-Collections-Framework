package collections;

public interface MyQueue<E> extends MyCollection<E> {
    boolean offer(E e);
    E poll();   // removes the head, or returns null if empty
    E peek();   // reads the head, or returns null if empty
}
