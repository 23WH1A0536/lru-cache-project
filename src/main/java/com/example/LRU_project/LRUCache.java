package com.example.LRU_project;

import java.util.*;
public class LRUCache {
    Node head, tail;
    int capacity;
    Map<Integer, Node> map;
    public LRUCache(int capacity) {
        this.capacity = capacity;
        map = new HashMap<>();
        head = new Node(-1, -1);
        tail = new Node(-1, -1);
        head.next = tail;
        tail.prev = head;
    }
    public void insert(Node n){
        Node after = head.next;
        n.next = after;
        n.prev = head;
        head.next = n;
        after.prev = n;
    }
    public void delete(Node n){
        Node before = n.prev;
        Node after = n.next;
        before.next = after;
        after.prev = before;
    }
   public void put(int key, int value) {
        if (map.containsKey(key)) {
            Node n = map.get(key);
            n.value = value;
            delete(n);
            insert(n);
        } 
        else {
            if (map.size() == capacity) {
                Node lru = tail.prev;
                delete(lru);
                map.remove(lru.key);
            }
            Node newNode = new Node(key, value);
            insert(newNode);
            map.put(key, newNode);
        }
    }
    public int get(int key) {
        if(!map.containsKey(key)){
            return -1;
        }
        Node n = map.get(key);
        delete(n);
        insert(n);
        return n.value;
    }
    public List<String> getCacheState() {
        List<String> state = new ArrayList<>();
        Node curr = head.next;

        while (curr != tail) {
            state.add(curr.key + ":" + curr.value);
            curr = curr.next;
        }
        return state;
    }
}

