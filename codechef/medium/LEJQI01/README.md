# LEJQI01

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

_Description not available._

## Solution

**Language:** c_cpp  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-15T13:28:06.916Z  

```c_cpp
class LruCache {
private:
    struct Node {
        int key, val;
        Node* prev;
        Node* next;
        Node(int k, int v) : key(k), val(v), prev(nullptr), next(nullptr) {}
    };

    int capacity;
    unordered_map<int, Node*> mp;
    Node* head;
    Node* tail;

    void removeNode(Node* node) {
        node->prev->next = node->next;
        node->next->prev = node->prev;
    }

    void insertFront(Node* node) {
        node->next = head->next;
        node->prev = head;
        head->next->prev = node;
        head->next = node;
    }

public:
    LruCache(int cacheCapacity) {
        capacity = cacheCapacity;
        head = new Node(-1, -1);
        tail = new Node(-1, -1);
        head->next = tail;
        tail->prev = head;
    }

    int getValue(int cacheKey) {
        auto it = mp.find(cacheKey);
        if (it == mp.end()) {
            return -1;
        }
        Node* node = it->second;
        removeNode(node);
        insertFront(node);
        return node->val;
    }

    void putValue(int cacheKey, int cacheValue) {
        auto it = mp.find(cacheKey);
        if (it != mp.end()) {
            Node* node = it->second;
            node->val = cacheValue;
            removeNode(node);
            insertFront(node);
            return;
        }

        if ((int)mp.size() == capacity) {
            Node* lru = tail->prev;
            mp.erase(lru->key);
            removeNode(lru);
            delete lru;
        }

        Node* newNode = new Node(cacheKey, cacheValue);
        insertFront(newNode);
        mp[cacheKey] = newNode;
    }
};
```

---

[View on CodeChef](https://www.codechef.com/problems/LEJQI01)