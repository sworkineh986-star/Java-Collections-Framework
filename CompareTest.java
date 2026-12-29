import collections.*;
import java.util.*;

/** Runs random operations on each class and on the java.util version, and compares them. */
public class CompareTest {
    static void check(boolean ok, String what) { if (!ok) throw new AssertionError(what); }

    static <T> List<T> items(Iterable<T> it) {
        List<T> l = new ArrayList<>();
        for (T t : it) l.add(t);
        return l;
    }

    public static void main(String[] args) {
        Random r = new Random(1);
        list(new MyArrayList<>(), r); list(new MyVector<>(), r); list(new MyLinkedList<>(), r);
        deque(new MyArrayDeque<>(), r); deque(new MyLinkedList<>(), r);
        set(new MyHashSet<>(), new HashSet<>(), r, false);
        set(new MyLinkedHashSet<>(), new LinkedHashSet<>(), r, true);
        set(new MyTreeSet<>(), new TreeSet<>(), r, true);
        map(new MyHashMap<>(), new HashMap<>(), r, false);
        map(new MyLinkedHashMap<>(), new LinkedHashMap<>(), r, true);
        map(new MyTreeMap<>(), new TreeMap<>(), r, true);

        MyPriorityQueue<Integer> a = new MyPriorityQueue<>();
        PriorityQueue<Integer> b = new PriorityQueue<>();
        for (int i = 0; i < 20000; i++) {
            int v = r.nextInt(100), op = r.nextInt(4);
            if (op < 2) { a.offer(v); b.offer(v); }
            else if (op == 2) check(Objects.equals(a.poll(), b.poll()), "pq poll");
            else check(a.remove(v) == b.remove(v), "pq remove");
            check(a.size() == b.size() && Objects.equals(a.peek(), b.peek()), "pq state");
        }
        MyStack<Integer> s = new MyStack<>();
        s.push(1); s.push(2);
        check(s.peek() == 2 && s.pop() == 2 && s.pop() == 1 && s.isEmpty(), "stack");
        System.out.println("All comparison tests passed");
    }

    static void list(MyList<Integer> a, Random r) {
        List<Integer> b = new ArrayList<>();
        for (int i = 0; i < 20000; i++) {
            int v = r.nextInt(50), op = r.nextInt(5), at = r.nextInt(b.size() + 1);
            if (op == 0) { a.add(v); b.add(v); }
            else if (op == 1) { a.add(at, v); b.add(at, v); }
            else if (op == 2) check(a.remove(Integer.valueOf(v)) == b.remove(Integer.valueOf(v)), "remove");
            else if (at < b.size()) {
                if (op == 3) check(a.removeAt(at).equals(b.remove(at)), "removeAt");
                else check(a.set(at, v).equals(b.set(at, v)), "set");
            }
            check(a.size() == b.size() && a.indexOf(v) == b.indexOf(v), "list state");
        }
        check(items(a).equals(b), "list order");
    }

    static void deque(MyDeque<Integer> a, Random r) {
        ArrayDeque<Integer> b = new ArrayDeque<>();
        for (int i = 0; i < 20000; i++) {
            int v = r.nextInt(50), op = r.nextInt(6);
            if (op == 0) { a.addFirst(v); b.addFirst(v); }
            else if (op == 1 || op == 2) { a.addLast(v); b.addLast(v); }
            else if (op == 3) check(Objects.equals(a.pollFirst(), b.pollFirst()), "pollFirst");
            else if (op == 4) check(Objects.equals(a.pollLast(), b.pollLast()), "pollLast");
            else check(a.remove(v) == b.remove(v), "deque remove");
            check(a.size() == b.size() && Objects.equals(a.peekFirst(), b.peekFirst())
                    && Objects.equals(a.peekLast(), b.peekLast()), "deque state");
        }
        check(items(a).equals(new ArrayList<>(b)), "deque order");
    }

    static void set(MySet<Integer> a, Set<Integer> b, Random r, boolean ordered) {
        for (int i = 0; i < 20000; i++) {
            int v = r.nextInt(500);
            if (r.nextBoolean()) check(a.add(v) == b.add(v), "set add");
            else check(a.remove(v) == b.remove(v), "set remove");
            check(a.size() == b.size() && a.contains(v) == b.contains(v), "set state");
        }
        if (ordered) check(items(a).equals(new ArrayList<>(b)), "set order");
        else check(new HashSet<>(items(a)).equals(b), "set content");
    }

    static void map(MyMap<Integer, Integer> a, Map<Integer, Integer> b, Random r, boolean ordered) {
        for (int i = 0; i < 20000; i++) {
            int k = r.nextInt(500);
            if (r.nextInt(3) > 0) check(Objects.equals(a.put(k, i), b.put(k, i)), "put");
            else check(Objects.equals(a.remove(k), b.remove(k)), "map remove");
            check(a.size() == b.size() && Objects.equals(a.get(k), b.get(k)), "map state");
        }
        List<Integer> keys = items(a.keys());
        if (ordered) check(keys.equals(new ArrayList<>(b.keySet())), "map order");
        else check(new HashSet<>(keys).equals(b.keySet()), "map keys");
    }
}
