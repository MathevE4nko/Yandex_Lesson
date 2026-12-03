void main() {
    Scanner scanner = new Scanner(System.in);
    int a = scanner.nextInt();
    int b = scanner.nextInt();
    int c = scanner.nextInt();
    if (a < c + b & b < a + c & c < a + b) {
        System.out.println("YES");
    } else {
        System.out.println("NO");
    }
}

