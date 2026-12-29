package collections;

/** Small demonstration of every class. */
public class Main {
    public static void main(String[] args) {
        String[] words = {"pear", "apple", "mango", "apple", "banana"};
        show("ArrayList", new MyArrayList<>(), words);
        show("LinkedList", new MyLinkedList<>(), words);
        show("Vector", new MyVector<>(), words);
        show("ArrayDeque", new MyArrayDeque<>(), words);
        show("HashSet", new MyHashSet<>(), words);
        show("LinkedHashSet", new MyLinkedHashSet<>(), words);
        show("TreeSet", new MyTreeSet<>(), words);

        MyStack<String> stack = new MyStack<>();
        for (String w : words) stack.push(w);
        System.out.println("Stack pop: " + stack.pop() + ", now " + stack);

        MyPriorityQueue<String> pq = new MyPriorityQueue<>();
        for (String w : words) pq.offer(w);
        StringBuilder order = new StringBuilder();
        while (!pq.isEmpty()) order.append(pq.poll()).append(' ');
        System.out.println("PriorityQueue poll order: " + order);

        count("HashMap", new MyHashMap<>(), words);
        count("LinkedHashMap", new MyLinkedHashMap<>(), words);
        count("TreeMap", new MyTreeMap<>(), words);
    }

    private static void show(String name, MyCollection<String> c, String[] words) {
        for (String w : words) c.add(w);
        System.out.println(name + ": " + c);
    }

    private static void count(String name, MyMap<String, Integer> map, String[] words) {
        for (String w : words) map.put(w, map.getOrDefault(w, 0) + 1);
        System.out.println(name + ": " + map);
    }
}
