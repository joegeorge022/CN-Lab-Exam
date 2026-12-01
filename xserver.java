import java.util.*;
import java.io.*;
import java.net.*;

public class server {
    public static void main(String[] args) throws Exception{
      DatagramSocket ds = new DatagramSocket(5500);
      System.out.println("Server started! ");

      DatagramPacket receivePacket = new DatagramPacket(new byte[2048],2048);
      ds.receive(receivePacket);
      String sentence = new String(receivePacket.getData(), 0, receivePacket.getLength());

      sentence = sentence.replace("lol","laughing out loud");

      byte[] sendData = sentence.getBytes();
      ds.send(new DatagramPacket(sendData,sendData.length,receivePacket.getAddress(),receivePacket.getPort()));

      ds.close();
      
      
    }
}
