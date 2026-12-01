import java.util.Scanner;

public class Functions14 {
    public static double Circumference(int n) {
        //n = radius
        double Circumference = (2 * 3.14 * n);
        System.out.println(Circumference);
        return n ;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println(Circumference(n));
}
    }
    

