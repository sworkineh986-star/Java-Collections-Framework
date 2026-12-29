package collections;

import java.util.*;

/** Circular array. All operations at both ends are O(1) amortised. Nulls not allowed. */
public class MyArrayDeque<E> implements MyDeque<E> {
    private Object[] data = new Object[16];
    private int head, size;

    private int slot(int i) { return (head + i) % data.length; }

    @SuppressWarnings("unchecked")
    private E at(int i) { return (E) data[slot(i)]; }

    private void grow() {
        if (size < data.length) return;
        Object[] bigger = new Object[size * 2];
        for (int i = 0; i < size; i++) bigger[i] = data[slot(i)];
        data = bigger;
        head = 0;
    }

    @Override public void addFirst(E e) {
        Objects.requireNonNull(e);
        grow();
        head = (head - 1 + data.length) % data.length;
        data[head] = e;
        size++;
    }

    @Override public void addLast(E e) {
        Objects.requireNonNull(e);
        grow();
        data[slot(size)] = e;
        size++;
    }

    @Override public E pollFirst() {
        if (size == 0) return null;
        E e = at(0);
        data[head] = null;
        head = slot(1);
        size--;
        return e;
    }

    @Override public E pollLast() {
        if (size == 0) return null;
        E e = at(size - 1);
        data[slot(size - 1)] = null;
        size--;
        return e;
    }

    @Override public E peekFirst() { return size == 0 ? null : at(0); }
    @Override public E peekLast() { return size == 0 ? null : at(size - 1); }
    @Override public boolean add(E e) { addLast(e); return true; }
    @Override public boolean offer(E e) { return add(e); }
    @Override public E poll() { return pollFirst(); }
    @Override public E peek() { return peekFirst(); }

    @Override public boolean remove(Object o) {
        for (int i = 0; i < size; i++) {
            if (at(i).equals(o)) {
                for (int j = i; j < size - 1; j++) data[slot(j)] = data[slot(j + 1)];
                pollLast();
                return true;
            }
        }
        return false;
    }

    @Override public int size() { return size; }
    @Override public void clear() { data = new Object[16]; head = size = 0; }

    @Override public Iterator<E> iterator() {
        return new Iterator<E>() {
            private int next;
            public boolean hasNext() { return next < size; }
            public E next() {
                if (!hasNext()) throw new NoSuchElementException();
                return at(next++);
            }
        };
    }

    @Override public String toString() { return asString(); }
}
