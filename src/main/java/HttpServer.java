import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class HttpServer {
    public static void main(String[] args) throws IOException {
        ServerSocket ss = new  ServerSocket(8083);
        System.out.println("Server Started");

        while(true){
            Socket socket = ss.accept();
            System.out.println("Client Connected");
            ClientHandler handler = new ClientHandler(socket);
            handler.handle();
        }
}
}
