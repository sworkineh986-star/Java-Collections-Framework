package collections;

import java.util.*;

/** Resizable array. get/set O(1), add at end O(1) amortised, insert/remove O(n). */
public class MyArrayList<E> implements MyList<E> {
    private Object[] data = new Object[10];
    private int size;

    private void grow() {
        if (size == data.length) data = Arrays.copyOf(data, size * 2);
    }

    @Override public boolean add(E e) { grow(); data[size++] = e; return true; }

    @Override public void add(int index, E e) {
        Objects.checkIndex(index, size + 1);
        grow();
        System.arraycopy(data, index, data, index + 1, size - index);
        data[index] = e;
        size++;
    }

    @SuppressWarnings("unchecked")
    @Override public E get(int index) { Objects.checkIndex(index, size); return (E) data[index]; }

    @Override public E set(int index, E e) { E old = get(index); data[index] = e; return old; }

    @Override public E removeAt(int index) {
        E old = get(index);
        System.arraycopy(data, index + 1, data, index, size - index - 1);
        data[--size] = null;
        return old;
    }

    @Override public int indexOf(Object o) {
        for (int i = 0; i < size; i++) if (Objects.equals(data[i], o)) return i;
        return -1;
    }

    @Override public boolean remove(Object o) {
        int i = indexOf(o);
        if (i < 0) return false;
        removeAt(i);
        return true;
    }

    @Override public boolean contains(Object o) { return indexOf(o) >= 0; }
    @Override public int size() { return size; }
    @Override public void clear() { data = new Object[10]; size = 0; }

    @Override public Iterator<E> iterator() {
        return new Iterator<E>() {
            private int next;
            public boolean hasNext() { return next < size; }
            public E next() {
                if (!hasNext()) throw new NoSuchElementException();
                return get(next++);
            }
        };
    }

    @Override public String toString() { return asString(); }
}
