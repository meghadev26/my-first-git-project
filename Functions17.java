import java.util.Scanner;

public class Functions17 {
    public static void raisedPower(int x , int n) {
        int raisedPower = (int) Math.pow(x, n);
        System.out.println(raisedPower);
        return;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        int n = sc.nextInt();

        raisedPower(x, n);
        sc.close();

    } 
}
