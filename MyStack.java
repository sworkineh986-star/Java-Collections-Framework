package collections;

import java.util.EmptyStackException;

/** Last in, first out. Extends Vector, as in the Java library. */
public class MyStack<E> extends MyVector<E> {
    public E push(E e) { add(e); return e; }

    public synchronized E peek() {
        if (isEmpty()) throw new EmptyStackException();
        return get(size() - 1);
    }

    public synchronized E pop() {
        E top = peek();
        removeAt(size() - 1);
        return top;
    }
}
