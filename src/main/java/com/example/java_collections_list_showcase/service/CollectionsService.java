package com.example.java_collections_list_showcase.service;

import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class CollectionsService {

    // ----------- Listas -----------
    private final List<String> arrayList = new ArrayList<>(Arrays.asList("Java", "Spring", "Collections"));
    private final List<String> linkedList = new LinkedList<>(Arrays.asList("Apple", "Banana", "Cherry"));
    private final List<String> vector = new Vector<>(Arrays.asList("One", "Two", "Three"));
    private final Stack<String> stack = new Stack<>();
    private final List<String> copyOnWriteList = new CopyOnWriteArrayList<>(Arrays.asList("Thread-safe1", "Thread-safe2"));
    private final List<String> immutableList = List.of("Inmutable1", "Inmutable2");

    // ----------- Sets -----------
    private final Set<String> hashSet = new HashSet<>(Arrays.asList("A", "B", "C"));
    private final Set<String> linkedHashSet = new LinkedHashSet<>(Arrays.asList("X", "Y", "Z"));
    private final Set<String> treeSet = new TreeSet<>(Arrays.asList("K", "L", "M"));

    // ----------- Maps -----------
    private final Map<String, String> hashMap = new HashMap<>();
    private final Map<String, String> linkedHashMap = new LinkedHashMap<>();
    private final Map<String, String> treeMap = new TreeMap<>();
    private final Map<String, String> concurrentHashMap = new ConcurrentHashMap<>();

    public CollectionsService() {
        // Stack
        stack.push("Task1");
        stack.push("Task2");
        stack.push("Task3");

        // HashMap
        hashMap.put("1", "Uno");
        hashMap.put("2", "Dos");

        linkedHashMap.put("A", "Alpha");
        linkedHashMap.put("B", "Beta");

        treeMap.put("C", "Charlie");
        treeMap.put("D", "Delta");

        concurrentHashMap.put("X", "Xray");
        concurrentHashMap.put("Y", "Yankee");
    }

    // ------------- List endpoints -------------
    public List<String> getArrayList() { return arrayList; }
    public List<String> getLinkedList() { return linkedList; }
    public List<String> getVector() { return vector; }
    public Stack<String> getStack() { return stack; }
    public List<String> getCopyOnWriteList() { return copyOnWriteList; }
    public List<String> getImmutableList() { return immutableList; }

    // ------------- Set endpoints -------------
    public Set<String> getHashSet() { return hashSet; }
    public Set<String> getLinkedHashSet() { return linkedHashSet; }
    public Set<String> getTreeSet() { return treeSet; }

    // ------------- Map endpoints -------------
    public Map<String, String> getHashMap() { return hashMap; }
    public Map<String, String> getLinkedHashMap() { return linkedHashMap; }
    public Map<String, String> getTreeMap() { return treeMap; }
    public Map<String, String> getConcurrentHashMap() { return concurrentHashMap; }

    // Stack operations
    public String popStack() { return stack.isEmpty() ? "Stack empty" : stack.pop(); }
    public String peekStack() { return stack.isEmpty() ? "Stack empty" : stack.peek(); }
}
