import java.util.Scanner;
public class Arrays4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of names: ");
        int size = sc.nextInt();
        String names[] = new String[size];

        //Input
        System.out.println("Enter the names: ");
        for(int i=0; i<size; i++) {
            names[i] = sc.next();
        }

        //Output
        System.out.println("The entered names are: ");
        for(int i=0; i<size; i++) {
            System.out.println("Name" + (i+1) + " is : " + names[i]);
        }

        sc.close();

    }
}
