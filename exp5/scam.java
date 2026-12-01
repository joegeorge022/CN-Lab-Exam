//Client.java
import java.util.*;

public class scam {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        System.out.print("Enter order of matrix: ");
        int n = sc.nextInt();

        int a[][] = new int[n][n];

        // Generate random matrix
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

            case 3: // Normal
                break;
        }

        // Display matrix
        System.out.println("\nGenerated Matrix:");

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++)
                System.out.print(a[i][j] + " ");
            System.out.println();
        }

        // Identify matrix type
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
    }
}

//Server.java
class Server {
    public static void main(String[] args) {
        System.out.println(" Server Active...");
        while (true) {
            continue;
        }
    }
}