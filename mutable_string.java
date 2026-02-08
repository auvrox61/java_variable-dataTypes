public class mutable_string {
    public static void main(String[] args){
        StringBuilder sb=new StringBuilder();
        sb.append("Hello");
        sb.append(" ");
        sb.append("Android");
        sb.append(" ");
        sb.append("World");
        System.out.println(sb.reverse());
        System.out.println(sb.toString());
        sb.insert(6,"beautiful ");
        System.out.println(sb.toString());
        sb.delete(5,12);
        System.out.println(sb.toString());
    }
}