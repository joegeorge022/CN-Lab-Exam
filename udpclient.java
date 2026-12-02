import java.net.*;
import java.util.*;

class udpclient {
    public static void main(String[] args) throws Exception {
        DatagramSocket ds = new DatagramSocket();
        Scanner sc = new Scanner(System.in);

        InetAddress ip = InetAddress.getByName("localhost");

        // Get input
        System.out.print("Enter message: ");
        String input = sc.nextLine();

        // Send data
        byte[] sendData = input.getBytes();

        ds.send(new DatagramPacket(sendData, sendData.length, ip, 5501));

        // Receive response
        DatagramPacket receivePacket = new DatagramPacket(new byte[2048], 2048);
        ds.receive(receivePacket);

        String output = new String(receivePacket.getData(), 0, receivePacket.getLength());

        System.out.println("Server: " + output);

        ds.close();
    }
}
