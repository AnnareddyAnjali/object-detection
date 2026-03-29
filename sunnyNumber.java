import java.util.*;

class sunnyNumber{
    public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    //int n = sc.nextInt();
        System.out.println("Enter the number:");
        int n = sc.nextInt();
     int num = n+1;
     double pn = Math.sqrt(num);
     if(pn-Math.floor(pn) == 0){
         System.out.println("sunny number");
     }
     else{
         System.out.println("not");
     }

    }

}