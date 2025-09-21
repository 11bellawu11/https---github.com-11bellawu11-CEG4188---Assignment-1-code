import java.io.*; import java.net.*;

public class Q7TCPServer {
    public static final int port  = 53333;
    public static void main (String[] args) throws IOException {
    
        ServerSocket server = new ServerSocket(port);
        System.out.println("Waiting for client message on port " + port);
        while (true) {
            Socket client = server.accept();
            OutputStream os = client.getOutputStream();
            InputStream is = client.getInputStream();
            PrintWriter out = new PrintWriter(os, true);
            BufferedReader in = new BufferedReader(new InputStreamReader(is));
            String recievedMessage = in.readLine();
            if (recievedMessage.equals("Hello TCP")){
                System.out.println("Client says: " + recievedMessage);
                System.out.println("Replying..");
                out.println("Back at you TCP");
                out.close(); in.close(); client.close();
            }
        }
        
    }

}