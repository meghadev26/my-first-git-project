import java.util.Scanner;

public class Functions18 {
    public static void printGCD(int a, int b) {
        while (b != 0) {
            int n = b;
            b = a % b;
            a = n;
        }
        System.out.println("Greatest Common Divisor is: " + a);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int a = sc.nextInt();
        int b = sc.nextInt();
        
        printGCD(a, b);
        sc.close();
    }
}
