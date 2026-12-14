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
