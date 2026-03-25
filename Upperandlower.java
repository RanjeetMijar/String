import java.util.Scanner;
public class Upperandlower {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter any Word: ");
        String word = sc.nextLine();
        System.out.println("The word is :" + word);
        System.out.println("Upper case of the word " + word + " is: " + word.toUpperCase());
        System.out.println("Lower case of the word " + word + " is: " + word.toLowerCase());
        
        
    }
}
