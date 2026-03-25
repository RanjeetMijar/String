import java.util.Scanner;
public class vowelinword {
    public static void main(String[] args) {
        int vowel = 0;
        int consonant = 0;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter any Word: ");
        String word = sc.nextLine();
        System.out.println("The word is :" + word);
        String str=word.toLowerCase();
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            if (ch == 'a' || ch == 'i' || ch == 'o' || ch == 'u') {
                vowel++;
            } else {
                consonant++;
            }
        }
        System.out.println("Total vowel word is: " + vowel);
        System.out.println("Total consonant word is: "+consonant);

}

}
