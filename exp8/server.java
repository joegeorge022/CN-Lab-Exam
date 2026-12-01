import java.net.*;
import java.util.*;

class server {
    public static void main(String[] args) throws Exception {
        DatagramSocket ds = new DatagramSocket(5503);
        while (true) {
            DatagramPacket receivePacket = new DatagramPacket(new byte[100],100);
            ds.receive(receivePacket);
            new Thread(() -> {
                try {
                    byte[] time = new Date().toString().getBytes();
                    ds.send(new DatagramPacket(time,time.length,
                        receivePacket.getAddress(),receivePacket.getPort()));
                } catch (Exception e) {}
            }).start();
        }
    }
}
