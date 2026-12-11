public class Strings16 {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("Mili");
        System.out.println(sb);

        sb.insert(2, 'i');
        System.out.println((sb));

        //Delete the extra 'ii'
        sb.delete(1, 3);
        System.out.println(sb);
    }
}
