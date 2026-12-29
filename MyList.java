package collections;

public interface MyList<E> extends MyCollection<E> {
    E get(int index);
    E set(int index, E e);
    void add(int index, E e);
    E removeAt(int index);
    int indexOf(Object o);
}
