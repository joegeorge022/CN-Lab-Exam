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











/* 
class TCPClient {
    public static void main(String[] args) throws Exception {
        Socket s = new Socket("localhost",5500);
        DataOutputStream out = new DataOutputStream(s.getOutputStream());
        BufferedReader in = new BufferedReader(
            new InputStreamReader(s.getInputStream()));
        Scanner sc = new Scanner(System.in);
        Random r = new Random();

        System.out.print("Enter N: ");
        int n=sc.nextInt();
        out.writeInt(n);

        for(int i=0;i<n;i++)
            for(int j=0;j<n;j++) {
                int x=r.nextInt(50)+1;
                System.out.print(x+" ");
                out.writeInt(x);
            }

        out.flush();
        System.out.println("\nType: "+in.readLine());
        s.close();
    }
}
*/
