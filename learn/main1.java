// Sentence reverse and Palindrome Checker
import java.util.*;

public class main1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter sentence: ");
        String str = sc.nextLine().toLowerCase();

        System.out.println("Lowercase: " + str);

        str = str.replaceAll(" ", "");
        System.out.println("Without spaces: " + str);

        String rev = new StringBuilder(str).reverse().toString();
        System.out.println("Reverse: " + rev);

        if (str.equals(rev))
            System.out.println("Palindrome");
        else
            System.out.println("Not Palindrome");
    }
}