public class user_profile {
    static class profile{
        private int userID;
        private String username;
        private String usermail;
        private int age;
        private boolean isVerified;
        private String gender;
        private double rating;
        profile(int a,String b,String c,int d,boolean e,String f,double g){
            this.userID=a;
            this.username=b;
            this.usermail=c;
            this.age=d;
            this.isVerified=e;
            this.gender=f;
            this.rating=g;
        }
        void display(){
            System.out.println("User ID : "+userID);
            System.out.println("Username : "+username);
            System.out.println("E-mail address : "+usermail);
            System.out.println("Age : "+age);
            System.out.println("Is Verified ? : "+isVerified);
            System.out.println("Gender : "+gender);
            System.out.println("Rating : "+rating+" (out of 5)");
        }
    }

    public static void main(String[] args){
        profile user=new profile(101,"auvro.km","auvro61@gmail.com",22,true,"Male",4.8);
        user.display();
    }
}