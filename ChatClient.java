import java.io.*;
import java.net.*;
public class ChatClient {
    public static void main(String[] args) {
        final String SERVER_IP = "192.168.1.10"; // <-- change to your server's local IP
        final int PORT = 5000;
        try (Socket socket = new Socket(SERVER_IP, PORT)) {
            System.out.println("Connected to the server!");
            BufferedReader input = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter output = new PrintWriter(socket.getOutputStream(), true);
            BufferedReader console = new BufferedReader(new InputStreamReader(System.in));
            String clientMsg, serverMsg;
            while (true) {
                System.out.print("You: ");
                clientMsg = console.readLine();
                output.println(clientMsg);
                if (clientMsg.equalsIgnoreCase("exit")) break;
                serverMsg = input.readLine();
                if (serverMsg == null || serverMsg.equalsIgnoreCase("exit")) break;
                System.out.println("Server: " + serverMsg);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
