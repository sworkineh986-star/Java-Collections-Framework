package collections;

import java.util.*;

/** Binary min-heap: the smallest element leaves first. offer/poll are O(log n). */
public class MyPriorityQueue<E extends Comparable<? super E>> implements MyQueue<E> {
    private final MyArrayList<E> heap = new MyArrayList<>();

    @Override public boolean offer(E e) {
        Objects.requireNonNull(e);
        heap.add(e);
        siftUp(heap.size() - 1);
        return true;
    }

    private void siftUp(int i) {
        while (i > 0) {
            int parent = (i - 1) / 2;
            if (heap.get(i).compareTo(heap.get(parent)) >= 0) return;
            swap(i, parent);
            i = parent;
        }
    }

    private void siftDown(int i) {
        while (2 * i + 1 < heap.size()) {
            int child = 2 * i + 1;
            if (child + 1 < heap.size() && heap.get(child + 1).compareTo(heap.get(child)) < 0) child++;
            if (heap.get(i).compareTo(heap.get(child)) <= 0) return;
            swap(i, child);
            i = child;
        }
    }

    private void swap(int a, int b) { heap.set(a, heap.set(b, heap.get(a))); }

    private void delete(int i) {
        E last = heap.removeAt(heap.size() - 1);
        if (i < heap.size()) {
            heap.set(i, last);
            siftDown(i);
            siftUp(i);
        }
    }

    @Override public E poll() {
        if (heap.isEmpty()) return null;
        E top = heap.get(0);
        delete(0);
        return top;
    }

    @Override public boolean remove(Object o) {
        int i = heap.indexOf(o);
        if (i < 0) return false;
        delete(i);
        return true;
    }

    @Override public E peek() { return heap.isEmpty() ? null : heap.get(0); }
    @Override public boolean add(E e) { return offer(e); }
    @Override public int size() { return heap.size(); }
    @Override public void clear() { heap.clear(); }
    /** Iterates in heap order, not sorted order (same as java.util.PriorityQueue). */
    @Override public Iterator<E> iterator() { return heap.iterator(); }
    @Override public String toString() { return asString(); }
}
