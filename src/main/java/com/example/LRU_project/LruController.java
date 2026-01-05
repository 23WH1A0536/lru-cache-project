package com.example.LRU_project;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/cache")
@CrossOrigin(origins = "*")
public class LruController {

    private LRUCache cache = null;

    // Initialize cache with dynamic capacity
    @GetMapping("/init")
    public String init(@RequestParam int capacity) {
        cache = new LRUCache(capacity);
        return "Cache initialized with capacity " + capacity;
    }

    // Put operation
    @GetMapping("/put")
    public String put(@RequestParam int key, @RequestParam int value) {
        if (cache == null) return "Initialize cache first";
        cache.put(key, value);
        return "Inserted (" + key + ", " + value + ")";
    }

    // Get operation
    @GetMapping("/get")
    public int get(@RequestParam int key) {
        if (cache == null) return -1;
        return cache.get(key);
    }

    // Get current cache state (MRU → LRU)
    @GetMapping("/state")
    public List<String> state() {
        if (cache == null) return List.of();
        return cache.getCacheState();
    }
}
