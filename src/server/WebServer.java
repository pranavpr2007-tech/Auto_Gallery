
package server;

import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;

import model.Car;
import inventory.CarInventory;

public class WebServer {

    public void startServer() {

        try {
            HttpServer server = HttpServer.create(
                    new InetSocketAddress(8080), 0);

            // Endpoint to provide car information
            server.createContext("/cars", exchange -> {

                ArrayList<Car> cars = CarInventory.getAllCars();

                StringBuilder json = new StringBuilder("[");

                for (int i = 0; i < cars.size(); i++) {

                    Car car = cars.get(i);

                    if (i > 0) {
                        json.append(",");
                    }

                    json.append("{")
                            .append("\"name\":\"").append(car.getName()).append("\",")
                            .append("\"category\":\"").append(car.getCategory()).append("\",")
                            .append("\"fuel\":\"").append(car.getFuelType()).append("\",")
                            .append("\"seating\":").append(car.getSeatingCapacity())
                            .append("}");
                }

                json.append("]");

                byte[] data = json.toString().getBytes(StandardCharsets.UTF_8);

                exchange.getResponseHeaders().set(
                        "Content-Type", "application/json; charset=UTF-8");

                exchange.sendResponseHeaders(200, data.length);
                exchange.getResponseBody().write(data);
                exchange.close();
            });

            // Endpoint to serve website files
            server.createContext("/", exchange -> {

                String url = exchange.getRequestURI().getPath();

                if (url.equals("/")) {
                    url = "/html/index.html";
                }

                Path base = Paths.get("resources").toAbsolutePath().normalize();
                Path file = base.resolve(url.substring(1)).normalize();

                if (!file.startsWith(base) || !Files.exists(file)) {

                    String message = "Page not found";
                    byte[] data = message.getBytes(StandardCharsets.UTF_8);

                    exchange.sendResponseHeaders(404, data.length);
                    exchange.getResponseBody().write(data);

                } else {

                    byte[] content = Files.readAllBytes(file);

                    if (url.endsWith(".css")) {
                        exchange.getResponseHeaders().set(
                                "Content-Type", "text/css");
                    } else if (url.endsWith(".png")) {
                        exchange.getResponseHeaders().set(
                                "Content-Type", "image/png");
                    } else {
                        exchange.getResponseHeaders().set(
                                "Content-Type", "text/html");
                    }

                    exchange.sendResponseHeaders(200, content.length);
                    exchange.getResponseBody().write(content);
                }

                exchange.close();
            });

            server.start();

            System.out.println("Auto Gallery server started!");
            System.out.println("Open http://localhost:8080");

        } catch (IOException e) {
            System.out.println("Error starting server: " + e.getMessage());
        }
    }
}
