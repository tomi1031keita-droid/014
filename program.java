import java.util.*;

public class program {

    static class Person {
        String name;
        int score;
        int time;

        Person(String name, int score, int time) {
            this.name = name;
            this.score = score;
            this.time = time;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int k = sc.nextInt();

        Person[] people = new Person[n];
        for (int i = 0; i < n; i++) {
            String name = sc.next();
            int score = sc.nextInt();
            int time = sc.nextInt();
            people[i] = new Person(name, score, time);
        }

        Arrays.sort(people, (a, b) -> {
            if (a.score != b.score) {
                return Integer.compare(b.score, a.score);
            }
            if (a.time != b.time) {
                return Integer.compare(a.time, b.time);
            }
            return a.name.compareTo(b.name);
        });

        // 1引いて番号調整
        System.out.println(people[k - 1].name);

        sc.close();
    }
}