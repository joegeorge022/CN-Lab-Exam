//Client.java
import java.util.*;

public class scam {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter sentence: ");
        String sentence = sc.nextLine();

        sentence = sentence.replace("tbh", "to be honest");
        sentence = sentence.replace("ig", "I guess");
        sentence = sentence.replace("tbf", "to be fair");
        sentence = sentence.replace("atm", "at the moment");
        sentence = sentence.replace("irl", "in real life");
        sentence = sentence.replace("lol", "laughing out loud");
        sentence = sentence.replace("asap", "as soon as possible");
        sentence = sentence.replace("omg", "oh my God");
        sentence = sentence.replace("ttyl", "talk to you later");
        sentence = sentence.replace("idk", "I don't know");
        sentence = sentence.replace("nvm", "never mind");

        System.out.println("Translated: " + sentence);
    }
}

//Server.java
class Server {
    public static void main(String[] args) {
        System.out.println(" Server Active...");
        while (true) {
            continue;
        }
    }
}