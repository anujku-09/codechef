# JVPREPJCF05

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Sort a Map by Values

You’re working on a leaderboard feature for a quiz app. The scores of users are stored in a `HashMap<String, Integer>`, where the key is the username and the value is their score.

Your task is to write a program that  **sorts this map by values in descending order**  (i.e., highest score first), and prints each key-value pair on a new line in the format:
`username: score`

### Input Format
- First line: An integer N, the number of entries in the map.
- Next N lines: Each line contains a username and score, separated by a space.
### Output Format
- Print the sorted key-value pairs (by score descending), one per line, in the format: username: score
### Constraints
- 1 <= N <= 1000
- username contains only lowercase letters and no spaces.
- 0 <= score <= 10^6
- No duplicate usernames.
### Sample 1:
Input
Output

```
4
alice 250
bob 450
carol 300
dave 400

```

```
bob: 450
dave: 400
carol: 300
alice: 250

```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-14T18:27:05.506Z  

```java
import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
    public static void main (String[] args) throws java.lang.Exception
    {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) return;

        int n = sc.nextInt();
        Map<String, Integer> scores = new HashMap<>();

        for (int i = 0; i < n; i++) {
            String username = sc.next();
            int score = sc.nextInt();
            scores.put(username, score);
        }

        var entries = new ArrayList<>(scores.entrySet());
        entries.sort(Map.Entry.comparingByValue(Comparator.reverseOrder()));

        for (Map.Entry<String, Integer> entry : entries) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
    }
}
```

---

[View on CodeChef](https://www.codechef.com/problems/JVPREPJCF05)