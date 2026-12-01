//CLIENT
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


//SERVER
import java.net.*;

public class server {
    public static void main(String[] args) throws Exception {
        DatagramSocket ds = new DatagramSocket(5501);
        System.out.println("Server Started");

        DatagramPacket receivePacket = new DatagramPacket(new byte[2048], 2048);
        ds.receive(receivePacket);
        String sentence = new String(receivePacket.getData(), 0, receivePacket.getLength());

        sentence = sentence.replace("tbh", "to be honest");
        sentence = sentence.replace("ig", "I guess");
        sentence = sentence.replace("tbf", "to be fair");
        sentence = sentence.replace("atm", "at the moment");
        sentence = sentence.replace("irl", "in real life");
        sentence = sentence.replace("lol", "laughing out loud");
        sentence = sentence.replace("asap", "as soon as possible");
        sentence = sentence.replace("omg", "oh my God");
        sentence = sentence.replace("ttyl", "talk to you later");
        sentence = sentence.replace("idk", "I don't know");
        sentence = sentence.replace("nvm", "never mind");

        byte[] sendData = sentence.getBytes();

        ds.send(new DatagramPacket(sendData, sendData.length,
                receivePacket.getAddress(), receivePacket.getPort()));

        ds.close();
    }
}
