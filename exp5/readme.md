### Experiment 5: Client–Server Communication Using TCP
    
#### Client Algorithm
1. Start.
2. Create a TCP socket and connect to the server.
3. Read the order N of the matrix.
4. Generate an N x N matrix with random numbers from 1 to 50.
5. Display the matrix and send N and its elements to the server.
6. Receive the matrix type from the server.
7. Display the matrix type.
8. Close the socket and stop.

#### Server Algorithm
1. Start.
2. Create a ServerSocket and wait for a client connection.
3. Accept the client connection.
4. Receive N and the matrix elements.
5. Check whether the matrix is diagonal, upper triangular, or lower triangular.
6. Send the matrix type to the client.
7. Close the socket and stop.

Longer Algorithm
## **Algorithm for Experiment 5: Matrix Type Identification using TCP Client-Server**

### **1. Client-side Algorithm**

1. Start the program.
2. Create a socket and connect to the server using IP address `localhost` and port number `9002`.
3. Create a Scanner object to get the order of the matrix (`n`) from the user.
4. Create an integer matrix of size `n × n`.
5. Fill the matrix with random numbers between 1 and 50.
6. Generate a random number between 0 and 3 to select the matrix type.
7. Use a switch statement to generate the selected matrix:
   - If the number is 0, generate an **Upper Triangular Matrix** by setting all elements below the main diagonal to zero.
   - If the number is 1, generate a **Lower Triangular Matrix** by setting all elements above the main diagonal to zero.
   - If the number is 2, generate a **Diagonal Matrix** by setting all non-diagonal elements to zero.
   - Otherwise, keep the matrix unchanged as a **Normal Matrix**.
8. Display the generated matrix.
9. Create an ObjectOutputStream to send data to the server.
10. Send the matrix order (`n`) and the matrix to the server.
11. Flush the output stream.
12. Create a DataInputStream to receive the result from the server.
13. Read and display the matrix type received from the server.
14. Close the socket.
15. Stop the program.

### **2. Server-side Algorithm**

1. Start the program.
2. Create a ServerSocket on port number `9002`.
3. Wait for a client connection using the `accept()` method.
4. Create an ObjectInputStream to receive data from the client.
5. Read the matrix order (`n`) and the matrix sent by the client.
6. Display the received matrix.
7. Initialize three Boolean variables: `upper`, `lower`, and `diagonal` to `true`.
8. Traverse the matrix using nested loops.
9. Check the matrix elements:
   - If an element below the main diagonal is non-zero, set `upper` to `false`.
   - If an element above the main diagonal is non-zero, set `lower` to `false`.
   - If any non-diagonal element is non-zero, set `diagonal` to `false`.
10. Identify the matrix type:
    - If `diagonal` is true, the matrix is a **Diagonal Matrix**.
    - Otherwise, if `upper` is true, it is an **Upper Triangular Matrix**.
    - Otherwise, if `lower` is true, it is a **Lower Triangular Matrix**.
    - Otherwise, it is a **Normal Matrix**.
11. Display the identified matrix type.
12. Create a DataOutputStream and send the result to the client using `writeUTF()`.
13. Close the socket and ServerSocket.
14. Stop the program.

