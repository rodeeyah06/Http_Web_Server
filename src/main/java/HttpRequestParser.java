import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class HttpRequestParser {

    public HttpRequest Parse(List<String> requestLine){
        String request = requestLine.get(0);
        String [] parts = request.split(" ");
        String method = parts[0];
        String path = parts[1];
        String Version = parts[2];

        Map<String,String> headers = new HashMap<>();
        for(int i = 1; i< requestLine.size(); i++){
            String Line = requestLine.get(i);
            String [] headerParts = Line.split(":",2);
            if (headerParts.length == 2) {
                headers.put(headerParts[0].trim(), headerParts[1].trim());
            }
        }
        return new HttpRequest(method,path,Version,headers);
    }
}
