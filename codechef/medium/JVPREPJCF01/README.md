# JVPREPJCF01

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Sort the Super Squad

You’ve been hired to build a superhero ranking system. Each superhero has a name, power level, and city. You need to sort a list of superheroes according to the following rules:

- Sort by power level in descending order.
- If two superheroes have the same power level, sort them by name in ascending order.
### Input Format
- The first line contains an integer N — the number of superheroes.
- The next N lines each contain the superhero's name, powerLevel, and city, separated by spaces.
### Output Format
- Print the sorted list of superheroes, one per line, in the following format: name (powerLevel) - city
### Constraints
- 1 <= N <= 1000
- 1 <= powerLevel <= 1000
- name and city contain only English letters without spaces.
### Sample 1:
Input
Output

```
4
Bolt 85 Metroville
Aqua 90 OceanCity
Blaze 85 Firetown
Zapper 92 ElectroCity

```

```
Zapper (92) - ElectroCity  
Aqua (90) - OceanCity  
Blaze (85) - Firetown  
Bolt (85) - Metroville

```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-14T18:23:59.325Z  

```java
import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
  static class Superhero {
        String name;
        int powerLevel;
        String city;

        Superhero(String name, int powerLevel, String city) {
            this.name = name;
            this.powerLevel = powerLevel;
            this.city = city;
        }
    }
	public static void main (String[] args) throws java.lang.Exception
	{
		Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) return;

        int n = sc.nextInt();
        List<Superhero> squad = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            String name = sc.next();
            int powerLevel = sc.nextInt();
            String city = sc.next();
            squad.add(new Superhero(name, powerLevel, city));
        }

        squad.sort(
            Comparator.comparingInt((Superhero s) -> s.powerLevel)
                      .reversed()
                      .thenComparing(s -> s.name)
        );

        for (Superhero s : squad) {
            System.out.println(s.name + " (" + s.powerLevel + ") - " + s.city);
        }
    }
}
```

---

[View on CodeChef](https://www.codechef.com/problems/JVPREPJCF01)