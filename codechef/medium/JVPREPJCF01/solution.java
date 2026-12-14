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