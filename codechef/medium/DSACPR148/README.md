# DSACPR148

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Largest Rectangle in Histogram

You are given an array $A_1, A_2, \dots, A_N$ of length $N$. $A$ represents a histogram which mean the height of the $i^{th}$ bar will be $A_i$ units and the width of each bar is $1$ unit.

Find the area of the largest rectangle in the histogram.

### Input Format
- The first line of input will contain a single integer $T$, denoting the number of test cases.
- The first line of each test case contains an integer $N$ - the length of the array $A$.
- The second line of each test case contains $N$ space-separated integers $A_1,A_2,\ldots,A_N$.
### Output Format

For each test case, output on a new line the area of the largest rectangle in the histogram.

### Constraints
- $1 \leq T \leq 100$
- $1 \leq N \leq 10^5$
- $1 \leq A_i \leq 10^9$
- The sum of $N$ over all test cases won't exceed $2 \cdot 10^5$.
### Subtasks
- Subtask 1 (30 points): $1 \leq N \leq 1000$
- Subtask 2 (70 points): No further constraints.
### Sample 1:
Input
Output

```
3
4
2 6 8 4
4
5 10 5 2
2
5 5

```

```
12
15
10

```

### Explanation:

 **Test case $1$** : Largest rectangle will create using $A_2$, $A_3$. So height will be $\min(6, 8) = 6$, width will be $2$. So area will be $12$.

 **Test case $2$** : Largest rectangle will create using $A_1$, $A_2$, $A_3$. So height will be $\min(5, 10, 5) = 5$, width will be $3$. So area will be $15$.

 **Test case $3$** : Largest rectangle will create using $A_1$, $A_2$. So height will be $\min(5, 5) = 5$, width will be $2$. So area will be $10$.

## Solution

**Language:** c_cpp  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-15T13:27:00.136Z  

```c_cpp
#include <bits/stdc++.h>
using namespace std;

void solve() {
    int n;
    cin >> n;
    vector<long long> a(n);
    for (int i = 0; i < n; i++) {
        cin >> a[i];
    }

    stack<int> st;
    long long maxArea = 0;

    for (int i = 0; i <= n; i++) {
        long long currHeight = (i == n) ? 0 : a[i];

        while (!st.empty() && currHeight < a[st.top()]) {
            long long height = a[st.top()];
            st.pop();
            long long width = st.empty() ? i : (i - st.top() - 1);
            maxArea = max(maxArea, height * width);
        }

        st.push(i);
    }

    cout << maxArea << "\n";
}

int main() {
    ios::sync_with_stdio(false);
    cin.tie(nullptr);

    int t;
    cin >> t;
    while (t--) {
        solve();
    }
    return 0;
}
```

---

[View on CodeChef](https://www.codechef.com/problems/DSACPR148)