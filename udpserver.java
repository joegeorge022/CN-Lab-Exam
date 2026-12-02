import java.net.*;

class udpserver {
    public static void main(String[] args) throws Exception {
        DatagramSocket ds = new DatagramSocket(5501);

        // Receive data
        DatagramPacket receivePacket = new DatagramPacket(new byte[2048], 2048);
        ds.receive(receivePacket);

        String input = new String(receivePacket.getData(), 0, receivePacket.getLength());

        // Process data
        String output = "Output";
        byte[] sendData = output.getBytes();

        ds.send(new DatagramPacket(sendData, sendData.length,
                receivePacket.getAddress(), receivePacket.getPort()));

        ds.close();
    }
}
