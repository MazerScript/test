import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpExchange;

import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;

public class MiniServer {
    public static void main(String[] args) throws IOException {
        // Crée un serveur sur le port 8080
        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);

        // Endpoint GET /hello
        server.createContext("/hello", new HelloHandler());

        // Lance le serveur
        server.setExecutor(null); // threads par défaut
        server.start();
        System.out.println("Serveur lancé sur http://localhost:8080/hello");
    }

    static class HelloHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            String response = "Hello Java Backend Natif 🚀";
            exchange.sendResponseHeaders(200, response.length());
            OutputStream os = exchange.getResponseBody();
            os.write(response.getBytes());
            os.close();
        }
    }
}
