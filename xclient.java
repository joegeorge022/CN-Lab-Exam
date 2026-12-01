import java.util.*;
import java.io.*;
import java.net.*;

public class client {
    public static void main(String[] args) throws Exception{
       DatagramSocket ds = new DatagramSocket();
       InetAddress ip = InetAddress.getByName("localhost");
       Scanner sc = new Scanner(System.in);

       System.out.println("Entere Sentence: ");
       byte[] sentence = sc.nextLine().getBytes();

       DatagramPacket sendData = new DatagramPacket(sentence,sentence.length,ip,5500);
       ds.send(sendData);

       DatagramPacket receivePacket = new DatagramPacket(new byte[2048],2048);
       ds.receive(receivePacket);

       String translated = new String(receivePacket.getData(), 0, receivePacket.getLength());
       System.out.println(translated);

    }
}