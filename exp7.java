//CLIENT
import java.net.*;
import java.io.*;

class ChatClient {
    public static void main(String[] args) throws Exception {
        Socket s = new Socket("localhost",5502);
        BufferedReader in = new BufferedReader(
            new InputStreamReader(s.getInputStream()));
        PrintWriter out = new PrintWriter(s.getOutputStream(),true);
        BufferedReader kb = new BufferedReader(
            new InputStreamReader(System.in));

        new Thread(() -> {
            try {
                String m;
                while ((m=in.readLine())!=null) System.out.println(m);
            } catch (Exception e) {}
        }).start();

        String m;
        while ((m=kb.readLine())!=null) {
            if (m.equalsIgnoreCase("exit")) break;
            out.println(m);
        }
        s.close();
    }
}


//SERVER
import java.net.*;
import java.io.*;
import java.util.*;

class ChatServer {
    static Vector<PrintWriter> clients = new Vector<>();

    public static void main(String[] args) throws Exception {
        ServerSocket ss = new ServerSocket(5502);
        while (true) {
            Socket s = ss.accept();
            new Thread(() -> {
                try {
                    BufferedReader in = new BufferedReader(
                        new InputStreamReader(s.getInputStream()));
                    PrintWriter out = new PrintWriter(
                        s.getOutputStream(), true);
                    clients.add(out);
                    String msg;
                    while ((msg = in.readLine()) != null)
                        for (PrintWriter c : clients) c.println(msg);
                    clients.remove(out);
                    s.close();
                } catch (Exception e) {}
            }).start();
        }
    }
}
