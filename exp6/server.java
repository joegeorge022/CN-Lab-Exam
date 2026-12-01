import java.net.*;

class server {
    public static void main(String[] args) throws Exception {
        DatagramSocket socket = new DatagramSocket(5501);
        System.out.println("Server Started");

        byte[] receivedData = new byte[2048];
        DatagramPacket receivedPacket = new DatagramPacket(receivedData, receivedData.length);
        socket.receive(receivedPacket);

        String sentence = new String(receivedPacket.getData(), 0, receivedPacket.getLength());
        System.out.println("Received: " + sentence);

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

        byte[] reply = sentence.getBytes();

        socket.send(new DatagramPacket(
                reply, reply.length,
                receivedPacket.getAddress(), receivedPacket.getPort()));

        socket.close();
    }
}
