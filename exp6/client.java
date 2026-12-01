import java.net.*;
import java.util.*;

public class client {
    public static void main(String[] args) throws Exception {
        DatagramSocket ds=new DatagramSocket();
        Scanner sc=new Scanner(System.in);
        InetAddress ip=InetAddress.getByName("localhost");

        System.out.print("Enter sentence: ");
        byte[] sentence = sc.nextLine().getBytes(); //get input and convert to byte in same line
        ds.send(new DatagramPacket(sentence,sentence.length,ip,5501));

        byte[] receiveData=new byte[2048];
        DatagramPacket receivePacket=new DatagramPacket(receiveData,receiveData.length);
        ds.receive(receivePacket);
        System.out.println(new String(receivePacket.getData(),0,receivePacket.getLength()));
        
        ds.close();
    }
}