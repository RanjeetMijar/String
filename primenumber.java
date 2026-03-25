
import java.util.Scanner;

public class primenumber {
    public static void main(String[] args) {
        int num;
        Scanner s1 = new Scanner(System.in);
        System.out.println("Enter any number");
        num = s1.nextInt();
        boolean isPrime = true;
        if (num < 2) {
            isPrime = false;
        } else {
            for (int i = 2; i <= num / 2; i++) {
                if (num % i == 0) {
                    isPrime = false;
                    break;
                } 
                else {
                    isPrime = true;
                }
            }
        }
        if (isPrime) {
            System.out.println("It is prime");
        }
        else {
            System.out.println("It is not prime");
        }
        s1.close();

    }
}