import java.io.*;
import java.util.*;

class scam {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter filename: ");
        String name = sc.nextLine();

        File f = new File(name);

        System.out.println("Server PID: " + ProcessHandle.current().pid());
        System.out.println("Thread ID: " + Thread.currentThread().threadId());

        if (f.exists()) {
            System.out.println("File Found");

            Scanner in = new Scanner(f);
            while (in.hasNextLine())
                System.out.println(in.nextLine());
        } else {
            System.out.println("File Not Found");
        }
    }
}
