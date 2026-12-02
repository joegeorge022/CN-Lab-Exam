import java.io.*;
import java.net.*;
import java.util.*;

class xserver {
    public static void main(String[] args) throws Exception {
        ServerSocket ss = new ServerSocket(5005);

        while (true) {
            Socket s = ss.accept();

            new Thread(() -> {
                try {
                    Scanner in = new Scanner(s.getInputStream());
                    PrintWriter out = new PrintWriter(s.getOutputStream(), true);

                    String name = in.nextLine();
                    File f = new File(name);

                    out.println("Server PID: " + ProcessHandle.current().pid());
                    out.println("Thread ID: " + Thread.currentThread().threadId());

                    if (f.exists()) {
                        out.println("File Found");

                        Scanner file = new Scanner(f);
                        while (file.hasNextLine())
                            out.println(file.nextLine());
                    } else {
                        out.println("File Not Found");
                    }

                    s.close();
                } catch (Exception e) {
                    System.out.println(e);
                }
            }).start();
        }
    }
}
