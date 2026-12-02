package extra;

//SENTENCE REVERSE AND PALINDROME CHECKER
import java.util.*;

public class main1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter sentence: ");
        String str = sc.nextLine();

        System.out.println("Uppercase: " + str.toUpperCase());
        System.out.println("Lowercase: " + str.toLowerCase());

        String newstr = str.replaceAll("\\s+", "");
        System.out.println("Without spaces: " + s);

        String rev = new StringBuilder(newstr).reverse().toString();
        System.out.println("Reverse: " + rev);

        if (s.equalsIgnoreCase(rev))
            System.out.println("Palindrome");
        else
            System.out.println("Not Palindrome");

        sc.close();
    }
}
