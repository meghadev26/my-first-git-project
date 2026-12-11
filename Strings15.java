public class Strings15 {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("Mili");
        System.out.println(sb);

        sb.insert(2, 'i');
        System.out.println((sb));

        //Delete the extra 'i'
        sb.delete(2, 3);
        System.out.println(sb);
    }
}
