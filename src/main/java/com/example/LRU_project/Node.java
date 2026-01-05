package com.example.LRU_project;
public class Node {
    int key;
    int value;
    Node prev;
    Node next;
    public Node(int key, int value) {
        this.key = key;
        this.value = value;
        prev = next = null;
    }
}   
