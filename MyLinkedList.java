package collections;

import java.util.*;

/** Doubly linked list. It is both a List and a Deque. Ends are O(1), index access O(n). */
public class MyLinkedList<E> implements MyList<E>, MyDeque<E> {
    private static class Node<E> {
        E item;
        Node<E> prev, next;
        Node(E item) { this.item = item; }
    }

    private Node<E> head, tail;
    private int size;

    /** Inserts a new node before "at"; a null "at" means at the end. */
    private void linkBefore(E e, Node<E> at) {
        Node<E> n = new Node<>(e);
        n.next = at;
        n.prev = (at == null) ? tail : at.prev;
        if (n.prev == null) head = n; else n.prev.next = n;
        if (at == null) tail = n; else at.prev = n;
        size++;
    }

    private E unlink(Node<E> n) {
        if (n.prev == null) head = n.next; else n.prev.next = n.next;
        if (n.next == null) tail = n.prev; else n.next.prev = n.prev;
        size--;
        return n.item;
    }

    private Node<E> node(int index) {
        Objects.checkIndex(index, size);
        Node<E> n = head;
        for (int i = 0; i < index; i++) n = n.next;
        return n;
    }

    @Override public boolean add(E e) { linkBefore(e, null); return true; }
    @Override public void add(int index, E e) {
        Objects.checkIndex(index, size + 1);
        linkBefore(e, index == size ? null : node(index));
    }
    @Override public E get(int index) { return node(index).item; }
    @Override public E set(int index, E e) {
        Node<E> n = node(index);
        E old = n.item;
        n.item = e;
        return old;
    }
    @Override public E removeAt(int index) { return unlink(node(index)); }

    @Override public int indexOf(Object o) {
        int i = 0;
        for (E e : this) {
            if (Objects.equals(e, o)) return i;
            i++;
        }
        return -1;
    }

    @Override public boolean remove(Object o) {
        for (Node<E> n = head; n != null; n = n.next)
            if (Objects.equals(n.item, o)) { unlink(n); return true; }
        return false;
    }

    @Override public void addFirst(E e) { linkBefore(e, head); }
    @Override public void addLast(E e) { linkBefore(e, null); }
    @Override public E pollFirst() { return head == null ? null : unlink(head); }
    @Override public E pollLast() { return tail == null ? null : unlink(tail); }
    @Override public E peekFirst() { return head == null ? null : head.item; }
    @Override public E peekLast() { return tail == null ? null : tail.item; }
    @Override public boolean offer(E e) { return add(e); }
    @Override public E poll() { return pollFirst(); }
    @Override public E peek() { return peekFirst(); }
    @Override public int size() { return size; }
    @Override public void clear() { head = tail = null; size = 0; }

    @Override public Iterator<E> iterator() {
        return new Iterator<E>() {
            private Node<E> next = head;
            public boolean hasNext() { return next != null; }
            public E next() {
                if (next == null) throw new NoSuchElementException();
                E e = next.item;
                next = next.next;
                return e;
            }
        };
    }

    @Override public String toString() { return asString(); }
}
