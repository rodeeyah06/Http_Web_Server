import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;

public class ClientHandler {
    private Socket socket;
    public ClientHandler(Socket socket) throws IOException {
        this.socket = socket;
    }
    public void handle() throws IOException {
        BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        List<String> requestLine = new ArrayList();
        String inputLine;
        while ((inputLine = in.readLine()) !=null) {
            if(inputLine.isEmpty()){
                break;
            }
        requestLine.add(inputLine);

        }
        HttpRequestParser httpRequestParser = new HttpRequestParser();
        HttpRequest request = httpRequestParser.Parse(requestLine);

        System.out.println("Method" + " "+request.getMethod());
        System.out.println("Path"+ " "+ request.getPath());

    }

       }


