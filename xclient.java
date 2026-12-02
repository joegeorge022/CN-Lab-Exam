import java.io.*;
import java.net.*;
import java.util.*;

public class xclient {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        Socket s = new Socket("localhost", 5005);
        PrintWriter out = new PrintWriter(s.getOutputStream(), true);

        System.out.print("Enter filename: ");
        String name = sc.nextLine();
        out.println(name);

        s.getInputStream().transferTo(System.out);

        s.close();
    }
}
