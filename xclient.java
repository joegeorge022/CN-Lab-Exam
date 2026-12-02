import java.io.*;
import java.net.*;
import java.util.*;

class xclient {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        Socket s = new Socket("localhost", 5006);

        Scanner in = new Scanner(s.getInputStream());
        PrintWriter out = new PrintWriter(s.getOutputStream(), true);

        System.out.print("Enter filename: ");
        out.println(sc.nextLine());

        while (in.hasNextLine()){
            System.out.println(in.nextLine());
        }

        s.close();
    }
}