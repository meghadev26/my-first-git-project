public class Recursion1 {
    public static void printNumb(int n) {
        if(n==0) {      // 3,4,5 line for base
            return;
        }
        System.out.println(n);
        printNumb(n-1);   //Recursion line
    }
    public static void main(String[] args) {
        int n=5;
        printNumb(n); // n=5  
    }
}
