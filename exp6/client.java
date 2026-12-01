import java.net.*;
import java.util.*;

class client {
    public static void main(String[] args) throws Exception {
        DatagramSocket socket = new DatagramSocket();
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter sentence: ");
        String sentence = sc.nextLine();

        byte[] message = sentence.getBytes();
        InetAddress ip = InetAddress.getByName("localhost");
        socket.send(new DatagramPacket(message, message.length, ip, 5501));

        byte[] receivedData = new byte[2048];
        DatagramPacket receivedPacket = new DatagramPacket(receivedData, receivedData.length);
        socket.receive(receivedPacket);

        String translatedSentence = new String(receivedPacket.getData(), 0, receivedPacket.getLength());
        System.out.println("Translated sentence: " + translatedSentence);

        socket.close();
    }
}
