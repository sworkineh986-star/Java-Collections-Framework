package collections;

/** Sorted map kept balanced as an AVL tree: O(log n). Null keys not allowed. */
public class MyTreeMap<K extends Comparable<? super K>, V> implements MyMap<K, V> {
    private class Node {
        K key;
        V value;
        Node left, right;
        int height = 1;
        Node(K key, V value) { this.key = key; this.value = value; }
    }

    private Node root;
    private int size;

    private int height(Node n) { return n == null ? 0 : n.height; }
    private void update(Node n) { n.height = 1 + Math.max(height(n.left), height(n.right)); }

    private Node rotateRight(Node n) {
        Node l = n.left;
        n.left = l.right;
        l.right = n;
        update(n);
        update(l);
        return l;
    }

    private Node rotateLeft(Node n) {
        Node r = n.right;
        n.right = r.left;
        r.left = n;
        update(n);
        update(r);
        return r;
    }

    private Node balance(Node n) {
        update(n);
        int diff = height(n.left) - height(n.right);
        if (diff > 1) {
            if (height(n.left.left) < height(n.left.right)) n.left = rotateLeft(n.left);
            return rotateRight(n);
        }
        if (diff < -1) {
            if (height(n.right.right) < height(n.right.left)) n.right = rotateRight(n.right);
            return rotateLeft(n);
        }
        return n;
    }

    @SuppressWarnings("unchecked")
    private Node find(Object key) {
        Node n = root;
        while (n != null) {
            int c = ((K) key).compareTo(n.key);
            if (c == 0) return n;
            n = c < 0 ? n.left : n.right;
        }
        return null;
    }

    @Override public V put(K key, V value) {
        java.util.Objects.requireNonNull(key);
        Node n = find(key);
        if (n != null) {
            V old = n.value;
            n.value = value;
            return old;
        }
        root = insert(root, key, value);
        size++;
        return null;
    }

    private Node insert(Node n, K key, V value) {
        if (n == null) return new Node(key, value);
        if (key.compareTo(n.key) < 0) n.left = insert(n.left, key, value);
        else n.right = insert(n.right, key, value);
        return balance(n);
    }

    @SuppressWarnings("unchecked")
    @Override public V remove(Object key) {
        Node n = find(key);
        if (n == null) return null;
        V old = n.value;
        root = delete(root, (K) key);
        size--;
        return old;
    }

    private Node delete(Node n, K key) {
        int c = key.compareTo(n.key);
        if (c < 0) n.left = delete(n.left, key);
        else if (c > 0) n.right = delete(n.right, key);
        else {
            if (n.left == null) return n.right;
            if (n.right == null) return n.left;
            Node next = n.right;                    // smallest key on the right side
            while (next.left != null) next = next.left;
            n.key = next.key;
            n.value = next.value;
            n.right = delete(n.right, next.key);
        }
        return balance(n);
    }

    public K firstKey() {
        if (root == null) throw new java.util.NoSuchElementException();
        Node n = root;
        while (n.left != null) n = n.left;
        return n.key;
    }

    public K lastKey() {
        if (root == null) throw new java.util.NoSuchElementException();
        Node n = root;
        while (n.right != null) n = n.right;
        return n.key;
    }

    @Override public V get(Object key) {
        Node n = find(key);
        return n == null ? null : n.value;
    }
    @Override public boolean containsKey(Object key) { return find(key) != null; }
    @Override public int size() { return size; }
    @Override public void clear() { root = null; size = 0; }

    @Override public MyList<K> keys() {
        MyList<K> list = new MyArrayList<>();
        inOrder(root, list);
        return list;
    }

    private void inOrder(Node n, MyList<K> list) {
        if (n == null) return;
        inOrder(n.left, list);
        list.add(n.key);
        inOrder(n.right, list);
    }

    @Override public String toString() { return asString(); }
}
