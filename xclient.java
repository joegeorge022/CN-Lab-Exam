import java.io.*;
import java.net.*;
import java.util.*;

public class xclient {
    public static void main(String[] args) throws Exception {
        Socket s = new Socket("localhost", 5008);
        Scanner sc = new Scanner(System.in);
        
        Scanner in = new Scanner(s.getInputStream());
        PrintWriter out = new PrintWriter(s.getOutputStream(), true);

        System.out.print("Enter your name: ");
        out.println(sc.nextLine());

        new Thread(() -> {
            while (in.hasNextLine())
                System.out.println(in.nextLine());
        }).start();

        while (true) {
            String msg = sc.nextLine();
            out.println(msg);
        }
    }
}
