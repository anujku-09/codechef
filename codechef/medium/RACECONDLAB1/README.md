# RACECONDLAB1

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

_Description not available._

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-14T18:40:01.966Z  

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

[View on CodeChef](https://www.codechef.com/problems/RACECONDLAB1)