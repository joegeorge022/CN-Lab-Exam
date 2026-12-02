import java.io.*;
import java.net.*;
import java.util.*;

class tcpserver {
    public static void main(String[] args) throws Exception {
        ServerSocket ss = new ServerSocket(5006);
        Socket s = ss.accept();

        Scanner in = new Scanner(s.getInputStream());
        PrintWriter out = new PrintWriter(s.getOutputStream(), true);

        String input = in.nextLine();
        System.out.println("Client: " + input);

        out.println("Output");

        s.close();
        ss.close();
    }
}



