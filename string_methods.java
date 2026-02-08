public class string_methods {
    public static void main(String[] args){
        String text="Welcome to the world of Android";
        System.out.println("In upper case : "+text.toUpperCase());
        System.out.println("In upper case : "+text.toLowerCase());
        System.out.println("Let's replace android with java : "+text.replace("Android", "Java"));
        String cuv="apple,banana,cherry";
        String[] csv=cuv.split(",");
        for(String fruit:csv){
            System.out.println("Fruit : "+fruit);
        }
    }
}