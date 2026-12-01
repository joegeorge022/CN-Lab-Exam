import java.net.*;

class client {
    public static void main(String[] args) throws Exception {
        DatagramSocket ds = new DatagramSocket();
        InetAddress ip = InetAddress.getByName("localhost");
        
        byte[] sendData = "TIME".getBytes();
        ds.send(new DatagramPacket(sendData, sendData.length, ip, 5503));

        DatagramPacket receivePacket = new DatagramPacket(new byte[100],100);
        ds.receive(receivePacket);
        String time = new String(receivePacket.getData(),0,receivePacket.getLength());
        System.out.println("Server Time: " + time);
        ds.close();
    }
}
