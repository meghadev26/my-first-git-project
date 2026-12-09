public class Strings4 {
    public static void main(String[] args) {
         //Concatenation
        String firstName = "Mili";
        String lastName = "Mohuri";                     //length => total number of printed output
        String fullName = firstName + " " + lastName;    // for example here it is 11(Mili Mohuri)
        System.out.println(fullName.length());           // 11 because space also count
        
        //charAt
        for(int i=0; i<fullName.length(); i++) {
            System.out.println(fullName.charAt(i));
        }
                                                        
    }
}
