package com.example.java_collections_list_showcase.controller;

import com.example.java_collections_list_showcase.service.CollectionsService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Stack;

@RestController
@RequestMapping("/collections")
public class CollectionsController {

    private final CollectionsService service;

    public CollectionsController(CollectionsService service) {
        this.service = service;
    }

    // -------- Lists --------
    @GetMapping("/arraylist")
    public List<String> getArrayList() {
        return service.getArrayList();
    }

    @GetMapping("/linkedlist")
    public List<String> getLinkedList() {
        return service.getLinkedList();
    }

    @GetMapping("/vector")
    public List<String> getVector() {
        return service.getVector();
    }

    @GetMapping("/stack")
    public Stack<String> getStack() {
        return service.getStack();
    }

    @GetMapping("/stack/peek")
    public String peekStack() {
        return service.peekStack();
    }

    @GetMapping("/stack/pop")
    public String popStack() {
        return service.popStack();
    }

    @GetMapping("/copyonwrite")
    public List<String> getCopyOnWriteList() {
        return service.getCopyOnWriteList();
    }

    @GetMapping("/immutablelist")
    public List<String> getImmutableList() {
        return service.getImmutableList();
    }

    // -------- Sets --------
    @GetMapping("/hashset")
    public Set<String> getHashSet() {
        return service.getHashSet();
    }

    @GetMapping("/linkedhashset")
    public Set<String> getLinkedHashSet() {
        return service.getLinkedHashSet();
    }

    @GetMapping("/treeset")
    public Set<String> getTreeSet() {
        return service.getTreeSet();
    }

    // -------- Maps --------
    @GetMapping("/hashmap")
    public Map<String, String> getHashMap() {
        return service.getHashMap();
    }

    @GetMapping("/linkedhashmap")
    public Map<String, String> getLinkedHashMap() {
        return service.getLinkedHashMap();
    }

    @GetMapping("/treemap")
    public Map<String, String> getTreeMap() {
        return service.getTreeMap();
    }

    @GetMapping("/concurrenthashmap")
    public Map<String, String> getConcurrentHashMap() {
        return service.getConcurrentHashMap();
    }
}

