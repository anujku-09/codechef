# HMTYUT16

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Word Frequency Counter

You’ve been assigned to build a simple analytics feature for a blogging platform. One of the most requested tools is a  **word frequency counter**  that shows how many times each word appears in a piece of text.

Your task is to implement a program that reads a block of text and outputs the frequency of each word,  **case-insensitively**, using Java's  **HashMap**  from the  **Collections Framework**.

- Read a single line of text.
- Split the line into words using space as the delimiter.
- Convert all words to lowercase.
- Count the frequency of each word using a HashMap.
- Print each word and its frequency sorted alphabetically by word.
### Input Format
- A single line of text T (words separated by spaces; no punctuation).
### Output Format
- For each unique word, print a line in the format: word: frequency
- The output must be sorted alphabetically by word.
### Constraints
- 1 <= length of T <= 10^4
- Text contains only lowercase and uppercase letters and spaces.
### Sample 1:
Input
Output

```
The cat chased the mouse and the cat ran away

```

```
and: 1
away: 1
cat: 2
chased: 1
mouse: 1
ran: 1
the: 3
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-14T18:19:02.042Z  

```java
import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		Scanner sc = new Scanner(System.in);
        if (!sc.hasNextLine()) return;

        String line = sc.nextLine().trim();
        if (line.isEmpty()) return;

        String[] words = line.split("\\s+");
        Map<String, Integer> freq = new HashMap<>();

        for (String w : words) {
            String word = w.toLowerCase();
            freq.put(word, freq.getOrDefault(word, 0) + 1);
        }

        List<String> keys = new ArrayList<>(freq.keySet());
        Collections.sort(keys);

        for (String key : keys) {
            System.out.println(key + ": " + freq.get(key));
        }
    }
}

```

---

[View on CodeChef](https://www.codechef.com/problems/HMTYUT16)