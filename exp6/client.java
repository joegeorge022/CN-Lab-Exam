import java.net.*;
import java.util.*;

public class client {
    public static void main(String[] args) throws Exception {
        DatagramSocket ds=new DatagramSocket();
        Scanner sc=new Scanner(System.in);
        InetAddress ip=InetAddress.getByName("localhost");

        System.out.print("Enter sentence: ");
        String sentence = sc.nextLine();
        byte[] sendData = sentence.getBytes();
        ds.send(new DatagramPacket(sendData,sendData.length,ip,5501));

        DatagramPacket receivePacket = new DatagramPacket(new byte[2048], 2048);
        ds.receive(receivePacket);

        String translated = new String(receivePacket.getData(), 0, receivePacket.getLength());
        System.out.println(translated);
        
        ds.close();
    }
}