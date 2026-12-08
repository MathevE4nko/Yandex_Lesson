import java.util.Scanner;
import java.util.TreeSet;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int a = scanner.nextInt();
        int b = scanner.nextInt();
        int c = scanner.nextInt();
        int count = 0;

        scanner.nextLine();

        String s = scanner.nextLine().trim();
        TreeSet<Integer> set = new TreeSet<>();

        for (int i = 0; i < s.length(); i++) {
            set.add(s.charAt(i) - '0');
        }
        for (int n : set) {

            if (n != a & n != b & n != c) {
                count++;
            }
        }
        System.out.println(count);
    }
}