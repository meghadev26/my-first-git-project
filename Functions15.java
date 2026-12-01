import java.util.Scanner;

public class Functions15 {
    public static String eligibleVoter(int n){
        if (n>18) {
             return "Eligible";
        } else {
            return "Not Eligible";
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
         int n = sc.nextInt();

         System.out.println(eligibleVoter(n));
    }
}
