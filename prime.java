import java.util.Scanner;
public class prime {

public static void main(String args[]) {
    Scanner scanner = new Scanner(System.in);
    System.out.println("enter a number:");
    int number = scanner.nextInt();

    if (isprime(number)){
        System.out.println(number + "is a prime number.");
    } else {
        System.out.println(number + "is not prime number");
    }
}
public static boolean isprime(int num) {
    for (int i = 2; i <= num/2; i++) {
    if (num % i == 0) {
        return false;
    }
    }
    return true;
}
}

  