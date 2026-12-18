public class Recursion2 {
    public static void printNumb(int n) {
        if(n==6) {      // 3,4,5 line for base
            return;
        }
        System.out.println(n);
        printNumb(n+1);   //Recursion line
    }
    public static void main(String[] args) {
        int n=1;
        printNumb(n); // n=1  
    }
}
