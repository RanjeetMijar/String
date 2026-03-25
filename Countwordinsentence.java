import java.util.Scanner;

public class Count {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter any Sentence: ");
        String sen = sc.nextLine();

        System.out.println("The sentence is: " + sen);

        if (sen == null || sen.trim().isEmpty()) {
            System.out.println("Word count: 0");
        } else {
            String[] wordArray = sen.trim().split("\\s+");
            System.out.println("Word count in given sentence is: " + wordArray.length);
        }

        sc.close();
    }
}