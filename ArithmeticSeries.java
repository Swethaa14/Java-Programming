import java.util.Scanner;

class ArithmeticSeries {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the first term: ");
        int a = sc.nextInt();
        System.out.println("Enter the common difference: ");
        int d = sc.nextInt();
        System.out.println("Enter the number of terms: ");
        int n = sc.nextInt();

        System.out.println("The arithmetic series is: ");
        for (int i = 0; i < n; i++) {
            System.out.print(a + i * d + " ");
        }
    }
}