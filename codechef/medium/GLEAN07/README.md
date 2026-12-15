# GLEAN07

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

_Description not available._

## Solution

**Language:** c_cpp  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-15T13:19:39.916Z  

```c_cpp
#include <bits/stdc++.h>
using namespace std;

void solve() {
    int n, m;
    cin >> n >> m;
    string s, t;
    cin >> s >> t;

    if (m > n) {
        cout << -1 << "\n";
        return;
    }

    int need[26] = {0};
    int required = 0;
    for (char c : t) {
        int idx = c - 'a';
        if (need[idx] == 0) required++;
        need[idx]++;
    }

    int window[26] = {0};
    int have = 0;
    int minLen = INT_MAX;
    int bestStart = -1;

    int left = 0;
    for (int right = 0; right < n; right++) {
        int rIdx = s[right] - 'a';
        window[rIdx]++;

        if (need[rIdx] > 0 && window[rIdx] == need[rIdx]) {
            have++;
        }

        while (have == required) {
            if (right - left + 1 < minLen) {
                minLen = right - left + 1;
                bestStart = left;
            }

            int lIdx = s[left] - 'a';
            window[lIdx]--;
            if (need[lIdx] > 0 && window[lIdx] < need[lIdx]) {
                have--;
            }
            left++;
        }
    }

    if (bestStart == -1) {
        cout << -1 << "\n";
    } else {
        cout << s.substr(bestStart, minLen) << "\n";
    }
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