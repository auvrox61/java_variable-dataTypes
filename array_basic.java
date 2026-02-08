public class array_basic {
    public static void main(String[] args){
        int[] scores=new int[5];
        scores[0]=77;
        scores[1]=32;
        scores[2]=16;
        scores[3]=31;
        scores[4]=90;
        for(int score:scores){
            System.out.println("Score : "+score);
        }
        String[] days={"Mon","Tue","Wed","Thu","Fri","Sat","Sun"};
        for(String day:days){
            System.out.println("Day : "+day);
        }
    }
}