import java.io.*; import java.net.*;

public class Q7UDPClient {
    public static void main (String[] args) throws IOException {
        InetAddress address = InetAddress.getByName("127.0.0.1");
        System.out.println("Connecting to UDP server on port " + Q7UDPServer.port);
        DatagramSocket socket = new DatagramSocket();
        String Message = "Hello UDP";
        byte[] Buffer_out = Message.getBytes();
        DatagramPacket packet_out = new DatagramPacket(Buffer_out, Buffer_out.length, address, Q7UDPServer.port);
        System.out.println("Sending message...");
        socket.send(packet_out);
        byte[] Buffer_in = new byte[256];
        DatagramPacket packet_in = new DatagramPacket(Buffer_in, Buffer_in.length);
        socket.receive(packet_in);
        String Response = new String(packet_in.getData());
        System.out.println("UDP server has replied with: " + Response);
        socket.close();

    }   
}