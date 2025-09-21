import java.io.*; import java.net.*;


public class Q7TCPClient {
    public static void main (String[] args) throws IOException{
    System.out.println("Connecting to TCP server on " + Q7TCPServer.port);
    Socket MySocket = new Socket("127.0.0.1", Q7TCPServer.port);

    OutputStream os = MySocket.getOutputStream();
    InputStream is = MySocket.getInputStream();
    PrintWriter out = new PrintWriter(os, true);
    BufferedReader in = new BufferedReader(new InputStreamReader(is));
    
    System.out.println("Sending message...");
    out.println("Hello TCP");
    String T = in.readLine();
    System.out.println("TCP server has replied with: " + T);

    out.close(); in.close(); MySocket.close();
    }

}
