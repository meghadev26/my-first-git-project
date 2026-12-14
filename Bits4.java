import java.util.Scanner;
public class Bits4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int oper = sc.nextInt();
        // oper=1 : set  , oper=0 : clear
        int n = 5; //binary conversion of 5 is 0101 . it's ans : 0111 -> dec 7
        int pos = 1;

        int bitMask = 1<<pos;
        if(oper == 1) {
            //set 
            int newNumber = bitMask | n;
            System.out.println(newNumber);
        } else {
            //clesr
            int newBitMask = ~(bitMask);
            int newNumber = newBitMask & n;
            System.out.println(newNumber);
        }
        sc.close();
    }
    
}
