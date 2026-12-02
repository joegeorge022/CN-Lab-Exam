import java.io.*;
import java.net.*;
import java.util.*;

class tcpclient {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        Socket s = new Socket("localhost", 5006);

        Scanner in = new Scanner(s.getInputStream());
        PrintWriter out = new PrintWriter(s.getOutputStream(), true);

        System.out.print("Enter message: ");
        String input = sc.nextLine();

        out.println(input);

        String response = in.nextLine();
        System.out.println("Server: " + response);

        s.close();
    }
}

