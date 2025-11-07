import java.io.*;
import java.net.*;

public class HelloWeb {
    public static void main(String[] args) throws IOException {
        int port = 8080;
        ServerSocket serverSocket = new ServerSocket(port);
        System.out.println("Server running on port " + port);

        while (true) {
            Socket socket = serverSocket.accept();
            OutputStream output = socket.getOutputStream();
            String response = "HTTP/1.1 200 OK\r\nContent-Type: text/plain\r\n\r\nHello from Java + Docker on AWS!";
            output.write(response.getBytes());
            output.flush();
            socket.close();
        }
    }
}
