import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        if (n <= 1) {
            System.out.println(1);
            return;
        }
        int a = 1;
        int b = 1;
        int sum = 2;

        for (int i = 3; i <= n; i++) {
            int c = a + b;
            sum += c;
            a = b;
            b = c;
        }
        System.out.print(sum);
    }
}

