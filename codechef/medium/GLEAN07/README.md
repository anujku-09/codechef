# GLEAN07

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Count Array Triplets

Given an array of integers, count all triplets where sum of any two elements equals the third element. A triplet can have any arrangement of elements (i.e., sum of first two equals third, or sum of first and third equals second, etc.).

### Input Format
- First line contains $T$, the number of test cases
- For each test case: First line contains $N$ Second line contains $N$ space-separated integers
### Output Format
- For each test case, print the count of valid triplets.
### Constraints
- $1 \leq T \leq 100$
- $1 \leq N \leq 10^3$
- $1 \leq arr_i \leq 10^5$
### Sample 1:
Input
Output

```
3
4
1 5 3 2
3
2 3 4
5
1 2 3 4 5
```

```
2
0
4
```

### Explanation:

 **Test Case 1:** 

- Two triplets: (1,2,3) and (2,3,5)
- 1 + 2 = 3 and 2 + 3 = 5

 **Test Case 2:** 

- No triplets exist where sum of two equals third

 **Test Case 3:** 

- Four triplets found: (1,4,5), (2,3,5), (1,3,4), (1,2,3)
- Having duplicate values can create multiple valid triplets

## Solution

**Language:** c_cpp  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-15T13:22:12.152Z  

```c_cpp
#include <bits/stdc++.h>
using namespace std;

void solve() {
    int n;
    cin >> n;
    vector<int> arr(n);
    for (int i = 0; i < n; i++) {
        cin >> arr[i];
    }

    sort(arr.begin(), arr.end());
    long long ans = 0;

    for (int k = n - 1; k >= 2; k--) {
        int l = 0, r = k - 1;
        while (l < r) {
            int sum = arr[l] + arr[r];
            if (sum < arr[k]) {
                l++;
            } else if (sum > arr[k]) {
                r--;
            } else {
                if (arr[l] == arr[r]) {
                    long long m = r - l + 1;
                    ans += m * (m - 1) / 2;
                    break;
                }
                long long cntL = 1, cntR = 1;
                while (l + 1 < r && arr[l] == arr[l + 1]) {
                    cntL++;
                    l++;
                }
                while (r - 1 > l && arr[r] == arr[r - 1]) {
                    cntR++;
                    r--;
                }
                ans += cntL * cntR;
                l++;
                r--;
            }
        }
    }

    cout << ans << "\n";
}

int main() {
    int t;
    cin >> t;
    while (t--) {
        solve();
    }
    return 0;
}
```

---

[View on CodeChef](https://www.codechef.com/problems/GLEAN07)