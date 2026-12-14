# GRPANGM

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Group Anagram

You are given $N$ strings consisting of lowercase English letters.
Two strings are called anagrams if they contain the same characters with the same frequency, possibly in a different order.

Your task is to group all anagrams together.

### Input Format
- The input consists of multiple lines. The first line contains a single integer $N$, the number of strings. The next $N$ lines each contain one string consisting of lowercase English letters.
### Output Format
- Print the grouped anagrams. Print each group on a new line in order of first occurrence. Print words of a group in their original order, separated by a single space.
### Constraints
- $1 \le N \le 100000$
- $1 \le |S_i| \le 100$
- All strings contain only lowercase English letters.
### Sample 1:
Input
Output

```
6
eat
tea
tan
ate
nat
bat
```

```
eat tea ate
tan nat
bat
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-14T18:40:00.492Z  

```java
import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
    public static void main (String[] args) throws java.lang.Exception
    {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String firstLine = br.readLine();
        if (firstLine == null || firstLine.trim().isEmpty()) return;

        int n = Integer.parseInt(firstLine.trim());
        Map<String, List<String>> groups = new LinkedHashMap<>();

        for (int i = 0; i < n; i++) {
            String word = br.readLine().trim();
            char[] chars = word.toCharArray();
            Arrays.sort(chars);
            String key = new String(chars);

            groups.computeIfAbsent(key, k -> new ArrayList<>()).add(word);
        }

        StringBuilder sb = new StringBuilder();
        for (List<String> group : groups.values()) {
            sb.append(String.join(" ", group)).append('\n');
        }
        System.out.print(sb.toString());
    }
}


```

---

[View on CodeChef](https://www.codechef.com/problems/GRPANGM)