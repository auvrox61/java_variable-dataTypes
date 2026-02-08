public class string_cmp {
    public static void main(String[] args){
        String a="hello";
        String b="hello";
        String c="HELLO";
        System.out.println("Is a and b the same? "+a.equals(b));
        System.out.println("Is b and c the same? "+b.equalsIgnoreCase(c));
    }
}