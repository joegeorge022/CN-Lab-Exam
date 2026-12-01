//CLIENT
import java.io.*;
import java.net.*;
import java.util.*;

public class TCPClient {
    public static void main(String[] args) throws Exception {

        Socket s = new Socket("localhost", 9002);

        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        DataOutputStream out =
            new DataOutputStream(s.getOutputStream());

        DataInputStream in =
            new DataInputStream(s.getInputStream());

        System.out.print("Enter order of matrix: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Invalid matrix size");
            s.close();
            return;
        }

        int a[][] = new int[n][n];

        // Generate random numbers from 1 to 50
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                a[i][j] = rand.nextInt(50) + 1;
            }
        }

        // Randomly select matrix type
        int type = rand.nextInt(4);

        switch (type) {

            case 0: // Upper Triangular
                for (int i = 0; i < n; i++)
                    for (int j = 0; j < n; j++)
                        if (i > j)
                            a[i][j] = 0;
                break;

            case 1: // Lower Triangular
                for (int i = 0; i < n; i++)
                    for (int j = 0; j < n; j++)
                        if (i < j)
                            a[i][j] = 0;
                break;

            case 2: // Diagonal
                for (int i = 0; i < n; i++)
                    for (int j = 0; j < n; j++)
                        if (i != j)
                            a[i][j] = 0;
                break;

            case 3: // Normal Matrix
                break;
        }

        System.out.println("\nGenerated Matrix:");

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++)
                System.out.print(a[i][j] + " ");
            System.out.println();
        }

        // Send matrix to server
        out.writeInt(n);

        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                out.writeInt(a[i][j]);

        out.flush();

        // Receive result
        String result = in.readUTF();

        System.out.println("\nMatrix Type: " + result);

        s.close();
    }
}



//SERVER 
import java.io.*;
import java.net.*;

public class TCPServer {
    public static void main(String[] args) throws Exception {

        ServerSocket ss = new ServerSocket(9002);

        System.out.println("Server waiting for connection...");

        Socket s = ss.accept();

        System.out.println("Client connected.");

        DataInputStream in =
            new DataInputStream(s.getInputStream());

        DataOutputStream out =
            new DataOutputStream(s.getOutputStream());

        // Receive matrix
        int n = in.readInt();
        int a[][] = new int[n][n];

        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                a[i][j] = in.readInt();

        System.out.println("\nReceived Matrix:");

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++)
                System.out.print(a[i][j] + " ");
            System.out.println();
        }

        // Check matrix type
        boolean upper = true;
        boolean lower = true;
        boolean diagonal = true;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {

                if (i > j && a[i][j] != 0)
                    upper = false;

                if (i < j && a[i][j] != 0)
                    lower = false;

                if (i != j && a[i][j] != 0)
                    diagonal = false;
            }
        }

        String result;

        if (diagonal)
            result = "Diagonal Matrix";
        else if (upper)
            result = "Upper Triangular Matrix";
        else if (lower)
            result = "Lower Triangular Matrix";
        else
            result = "Normal Matrix";

        System.out.println("\nMatrix Type: " + result);

        // Send result to client
        out.writeUTF(result);
        out.flush();

        s.close();
        ss.close();
    }
}