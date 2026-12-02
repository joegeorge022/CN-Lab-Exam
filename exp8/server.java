import java.net.*;
import java.util.*;

class server {
    public static void main(String[] args) throws Exception {
        DatagramSocket ds = new DatagramSocket(5503);
        System.out.println("Server Started");
        
        while (true) {
            DatagramPacket receivePacket = new DatagramPacket(new byte[100], 100);
            ds.receive(receivePacket);

            byte[] time = new Date().toString().getBytes();

            DatagramPacket sendPacket = new DatagramPacket(
                time, time.length,receivePacket.getAddress(),receivePacket.getPort());

            ds.send(sendPacket);
        }
    }
}
