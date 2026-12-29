package collections;

/** Like ArrayList, but its methods are synchronized (thread-safe one call at a time). */
public class MyVector<E> extends MyArrayList<E> {
    @Override public synchronized boolean add(E e) { return super.add(e); }
    @Override public synchronized void add(int i, E e) { super.add(i, e); }
    @Override public synchronized E get(int i) { return super.get(i); }
    @Override public synchronized E set(int i, E e) { return super.set(i, e); }
    @Override public synchronized E removeAt(int i) { return super.removeAt(i); }
    @Override public synchronized boolean remove(Object o) { return super.remove(o); }
    @Override public synchronized int indexOf(Object o) { return super.indexOf(o); }
    @Override public synchronized int size() { return super.size(); }
    @Override public synchronized void clear() { super.clear(); }
}
