import java.util.Scanner;
public class factorial {
    public static void main(String args[]) {
        int factorial = 1;
        Scanner scanner = new Scanner(System.in);
        int number = 5;

        for (int i = 1; i <= number; i++){
            factorial = factorial * i;
        }
        System.out.println("factorial number is :" +factorial);
    }
}


