import server.WebServer;

public class Main {

    public static void main(String[] args) {

        System.out.println("Welcome to Auto Gallery!");

        WebServer server = new WebServer();
        server.startServer();

    }
}