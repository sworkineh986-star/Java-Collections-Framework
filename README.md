# Java Collections Framework, implemented from scratch

Own versions of the collection hierarchy and of Map. Java 9 or newer.

    javac -d out src/collections/*.java test/CompareTest.java
    java -cp out collections.Main
    java -cp out CompareTest

| Class | Implements / extends | Data structure | Order |
|---|---|---|---|
| MyArrayList | MyList | resizable array | insertion / index |
| MyLinkedList | MyList, MyDeque | doubly linked list | insertion / index |
| MyVector | extends MyArrayList | synchronized array | insertion / index |
| MyStack | extends MyVector | array | last in, first out |
| MyPriorityQueue | MyQueue | binary heap | smallest first on poll |
| MyArrayDeque | MyDeque | circular array | both ends |
| MyHashSet | MySet | hash map | none |
| MyLinkedHashSet | extends MyHashSet | linked hash map | insertion |
| MyTreeSet | MySortedSet | AVL tree | sorted |
| MyHashMap | MyMap | hash table with chaining | none |
| MyLinkedHashMap | extends MyHashMap | hash table + linked list | insertion |
| MyTreeMap | MyMap | AVL tree | sorted |

These are learning versions with the core methods only. Unlike java.util, they have no
iterator removal or fail-fast checks. The library TreeMap uses a red-black tree, not AVL.
