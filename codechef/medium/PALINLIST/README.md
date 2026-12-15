# PALINLIST

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Check if Linked List is Palindrome

Chef has been given a singly linked list containing integers.
He wants to check whether the given linked list forms a  **palindrome**  — i.e., it reads the same forwards and backwards.

Your task is to help Chef determine if the linked list is a palindrome.

## Function Declaration
### Function Name

$isPalindrome$ – This function checks whether a singly linked list is a palindrome.

### Parameters
- $head$ : A pointer to the head node of the singly linked list.
### Return Value
- Returns $true$ if the linked list is a palindrome.
- Returns $false$ otherwise.
## Constraints
- $1 \leq N \leq 10^5$, where $N$ is the number of nodes in the linked list.
- $0 \leq$ Value stored in each node $\leq 9$
- The linked list is singly linked

 *The input and output formats provided below are only for testing with custom inputs. You only need to complete the core logic function.* 

### Input Format
- The first line contains a single integer $N$ — the number of nodes in the linked list.
- The second line contains $N$ space-separated integers representing the values of the linked list nodes in order.
### Output Format
- Print $YES$ if the linked list is a palindrome.
- Otherwise, print $NO$.
### Sample 1:
Input
Output

```
5
1 2 3 2 1

```

```
YES

```

### Explanation:

In the first case, the list `1 -> 2 -> 3 -> 2 -> 1` reads the same backward.

### Sample 2:
Input
Output

```
4
1 2 3 4

```

```
NO

```

### Explanation:

In the second case, 1 -> 2 -> 3 -> 4 does not read the same backward.

## Solution

**Language:** c_cpp  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-15T13:26:05.258Z  

```c_cpp
/*
struct Node {
    int val;
    Node* next;
    Node(int x) : val(x), next(NULL) {}
};
*/

Node* reverseList(Node* head) {
    Node* prev = nullptr;
    Node* curr = head;
    while (curr != nullptr) {
        Node* nextNode = curr->next;
        curr->next = prev;
        prev = curr;
        curr = nextNode;
    }
    return prev;
}

bool isPalindrome(Node* head) {
    if (!head || !head->next) {
        return true;
    }

    Node* slow = head;
    Node* fast = head;
    while (fast->next && fast->next->next) {
        slow = slow->next;
        fast = fast->next->next;
    }

    Node* secondHalfHead = reverseList(slow->next);
    Node* p1 = head;
    Node* p2 = secondHalfHead;
    bool ok = true;

    while (p2 != nullptr) {
        if (p1->val != p2->val) {
            ok = false;
            break;
        }
        p1 = p1->next;
        p2 = p2->next;
    }

    slow->next = reverseList(secondHalfHead);
    return ok;
}
```

---

[View on CodeChef](https://www.codechef.com/problems/PALINLIST)