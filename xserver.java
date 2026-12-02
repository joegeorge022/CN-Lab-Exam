import java.io.*;
import java.net.*;
import java.util.*;

public class xserver extends Thread {
    static Vector<PrintWriter> clients = new Vector<>();
    Socket s;

    xserver(Socket s) {
        this.s = s;
    }

    static void broadcast(String msg, PrintWriter sender) {
        System.out.println(msg);

        for (PrintWriter out : clients) {
            if (out != sender)
                out.println(msg);
        }
    }

    public void run() {
        try {
            Scanner in = new Scanner(s.getInputStream());
            PrintWriter out = new PrintWriter(s.getOutputStream(), true);

            String name = in.nextLine();
            clients.add(out);

            broadcast(name + " joined the chat.", out);

            while (in.hasNextLine()) {
                String msg = in.nextLine();
                broadcast(name + ": " + msg, out);
            }

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public static void main(String[] args) throws Exception {
        ServerSocket ss = new ServerSocket(5008);

        while (true) {
            Socket s = ss.accept();
            new xserver(s).start();
        }
    }
}
