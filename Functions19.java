import java.util.Scanner;

public class Functions19 {
    public static void printFibonacci(int n) {
        int a = 0;
        int b = 1;

        for (int i = 1; i <= n; i++) {
            System.out.print(a + " ");

            // Calculate the next term by adding the previous two
            int nextTerm = a + b;
            a = b;
            b = nextTerm;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        
        printFibonacci(n);
        sc.close();
    }
}
