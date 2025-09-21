import com.sun.net.HttpServer;
import com.sun.net.HttpHandler;
import com.sun.net.HttpExchange;

import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;

public class MinServer {

    public statis void main (String[] args) throws IOException {

        //créer le serveur sur le port 8080
        HttpServer server = HttpServer.create(new InetSocketAdress(8080), 0);
        server.createContext("/hello", new HelloHandler());

        server.setExecutor(null);
        server.start();
        System.out.println("Serveur lancé sur http://localhost:8080/hello")
    }
}