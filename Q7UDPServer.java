import java.io.*; import java.net.*;

public class Q7UDPServer {
    public static final int port  = 53444;
    public static void main (String[] args) throws IOException{
    DatagramSocket socket = new DatagramSocket(port); // establish socket and listen
    byte[] Buffer_in = new byte[256];
    DatagramPacket packet_in = new DatagramPacket(Buffer_in, Buffer_in.length);
    System.out.println("Waiting for client message on port " + port);

        while (true) {
            socket.receive(packet_in);
            String IncomingData = new String(packet_in.getData());
            if (IncomingData.trim().equals("Hello UDP")) {
                System.out.println("Client says: " + IncomingData);
                System.out.println("Replying..");
                String reply = "Back at you UDP";
                byte[] Buffer_out = reply.getBytes();
                InetAddress Add = packet_in.getAddress();
                int P = packet_in.getPort();
                DatagramPacket packet_out = new DatagramPacket(Buffer_out, Buffer_out.length, Add, P);
                socket.send(packet_out);
            }
        }
        
    }   
}
