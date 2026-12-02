//Count Vowels, Consonants, Word Count
import java.util.*;

public class main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int v = 0, c = 0;

        System.out.println("Enter Sentence: ");
        String str = sc.nextLine().toLowerCase();
        String[] words = str.trim().split(" ");

        for (char ch : str.toCharArray()) {
            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
              v++;
            }
            else if (ch >= 'a' && ch <= 'z') {
              c++;
            }
        }

        System.out.println("Vowel count: " + v);
        System.out.println("Consonant count: " + c);
        System.out.println("Word count: " + words.length);
    }
}
