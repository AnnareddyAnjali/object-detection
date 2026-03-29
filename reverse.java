import java.util.Scanner;
public class reverse {
public static void main(String args[]){
    int no, rev=0,r,a;
    Scanner scanner = new Scanner(System.in);
    System.out.println("enter any number : ");
    no = scanner.nextInt();
    a = no;
    while(no>0)
    {
        r = no%10;
        rev = rev*10+r;
        no=no/10;
    }
    System.out.println("reverse : " + rev);

    }
}