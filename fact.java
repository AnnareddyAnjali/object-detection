import java.util.Scanner;

public class fact {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number:");
        int n = sc.nextInt();
        sc.close();  

        if (isPetersonNumber(n)) {
            System.out.println(n + " is a Peterson number.");
        } else {
            System.out.println(n + " is not a Peterson number.");
        }
    }
    public static boolean isPetersonNumber(int n) {
        int originalNumber = n;
        int sum = 0;
        
        while (n != 0) {
            int rem = n % 10;
            sum += factorial(rem);
            n = n / 10;
        }
        
        return sum == originalNumber;
    }

    public static int factorial(int num) {
        int fact = 1;
        for (int i = 1; i <= num; i++) {
            fact *= i;
        }
        return fact;
    }
}