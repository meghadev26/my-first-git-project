public class Strings5 {
    public static void main(String[] args) {
        //compare
        String name1 = "Mili";
        String name2 = "Mili";

        //1 s1 > s2 : +ve value
        //2 s1 == s2 : 0
        //3 s1 < s2 : -ve value
        // the bigger strings b/w in "hello and cello" is hello and smaller strings is cello 
        // because "c" letter is first and "h" letter is last in alphabatically 

        //the bigger strings b/w in "aahello and aacello" is aahello and smaller strings is aacello 
        // because "c" letter is first and "h" letter is last in alphabatically 

        if(name1.compareTo(name2) == 0) {
            System.out.println("String are equal");
        } else {
            System.out.println("String are not equal");
        }
    }
}
