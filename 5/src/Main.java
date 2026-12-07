import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        long a = scanner.nextLong();
        long b = scanner.nextLong();
        long c = scanner.nextLong();

        double disc = (double) b * b - 4.0 * a * c;

        if (disc < 0) {
            System.out.println(0);
        } else if (disc == 0) {
            System.out.println(1);
            System.out.println(-b / (2.0 * a));
        } else {
            double x1 = (-b + Math.sqrt(disc)) / (2.0 * a);
            double x2 = (-b - Math.sqrt(disc)) / (2.0 * a);

            if (x1 == x2) {
                System.out.println(1);
                System.out.println(x1);
            } else {
                System.out.println(2);
                System.out.println(x2 + " " + x1);
            }
        }
    }
}