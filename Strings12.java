public class Strings12 {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("Mili");
        System.out.println(sb);

        //char at index 0
        System.out.println(sb.charAt(0));

        //set char at index 0
        sb.setCharAt(0, 'L');
        System.out.println(sb);
    }
}
