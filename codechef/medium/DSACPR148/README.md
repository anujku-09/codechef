# DSACPR148

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

_Description not available._

## Solution

**Language:** c_cpp  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-15T13:26:35.028Z  

```c_cpp
/*
struct Node {
    int data;
    Node* next;
    Node(int val) {
        data = val;
        next = NULL;
    }
};
*/

Node* deleteMiddle(Node* head) {
    if (!head || !head->next) {
        delete head;
        return nullptr;
    }

    Node* slow = head;
    Node* fast = head->next->next;

    while (fast && fast->next) {
        slow = slow->next;
        fast = fast->next->next;
    }

    Node* mid = slow->next;
    slow->next = mid->next;
    delete mid;

    return head;
}

```

---

[View on CodeChef](https://www.codechef.com/problems/DSACPR148)