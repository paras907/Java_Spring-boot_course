import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.net.InetSocketAddress;

public class MainSever {
    void main() throws IOException {
        IO.println("Hey program started..");

        HttpServer httpServer = HttpServer.create(
                new InetSocketAddress(8080), 0
        );


        httpServer.createContext("/hello", exchange -> {
            byte[] response = "Hello from java".getBytes();
            exchange.sendResponseHeaders(200, response.length);
            try (var output = exchange.getResponseBody()) {
                output.write(response);
            }
        });

        httpServer.start();

    }
}
