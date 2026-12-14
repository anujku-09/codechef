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