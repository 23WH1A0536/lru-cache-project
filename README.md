# LRU Cache Visualizer

## Overview
The **LRU (Least Recently Used) Cache Visualizer** is a simple web application that demonstrates the working of the Least Recently Used (LRU) Cache replacement algorithm. It consists of a Java backend that implements the LRU Cache logic and an HTML frontend that allows users to interact with the cache through a simple interface.

The application enables users to insert, update, retrieve, and visualize cache entries while automatically removing the least recently used item when the cache reaches its maximum capacity.

---

## Features
- Insert key-value pairs into the cache.
- Retrieve values using a key.
- Automatically evict the least recently used entry when the cache is full.
- Display the current state of the cache.
- Simple and user-friendly interface.

---

## Technologies Used

- **Frontend:** HTML
- **Backend:** Java
- **Data Structures:** HashMap, Doubly Linked List

---


## How It Works

1. The user enters cache operations through the HTML interface.
2. The request is processed by the Java application.
3. The LRU Cache updates its contents based on the operation.
4. If the cache capacity is exceeded, the least recently used item is removed.
5. The updated cache state is displayed to the user.

---

## Supported Operations

### Put(Key, Value)
- Adds a new key-value pair.
- Updates the value if the key already exists.
- Removes the least recently used item if the cache is full.

### Get(Key)
- Retrieves the value associated with the given key.
- Marks the key as the most recently used.
- Returns `-1` if the key does not exist.

---

## Applications

- Operating Systems
- Web Browsers
- Database Systems
- API Response Caching
- Memory Management
- Content Delivery Networks (CDNs)

---

## Future Enhancements

- Add CSS for a responsive UI.
- Allow users to set cache capacity dynamically.
- Visualize cache operations using animations.
- Display operation history.
- Integrate REST APIs for real-time interaction.

