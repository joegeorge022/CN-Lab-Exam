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








/* 
class TCPServer {
    public static void main(String[] args) throws Exception {
        ServerSocket ss = new ServerSocket(5500);
        Socket s = ss.accept();
        DataInputStream in = new DataInputStream(s.getInputStream());
        PrintWriter out = new PrintWriter(s.getOutputStream(), true);

        int n = in.readInt(), a[][] = new int[n][n];
        for (int i=0;i<n;i++)
            for (int j=0;j<n;j++) a[i][j]=in.readInt();

        boolean u=true,l=true,d=true;
        for(int i=0;i<n;i++)
            for(int j=0;j<n;j++) {
                if(i>j && a[i][j]!=0) u=false;
                if(i<j && a[i][j]!=0) l=false;
                if(i!=j && a[i][j]!=0) d=false;
            }

        out.println(d?"Diagonal":u?"Upper Triangular":
                    l?"Lower Triangular":"Neither");
        s.close(); ss.close();
    }
}
*/
