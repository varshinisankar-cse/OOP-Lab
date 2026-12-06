
import java.io.*;
import java.net.*;

public class Server {

    public static void main(String[] args) {
        int port = 5000;

        try (ServerSocket serverSocket = new ServerSocket(port)) {

            System.out.println("Server started on port " + port);
            System.out.println("Waiting for clients...");

            while (true) {
                try (Socket socket = serverSocket.accept();
                     BufferedReader input = new BufferedReader(
                             new InputStreamReader(socket.getInputStream()));
                     PrintWriter output = new PrintWriter(
                             socket.getOutputStream(), true)) {

                    System.out.println("Client Connected Successfully");

                    String message = input.readLine();

                    if (message == null) {
                        message = "";
                    }

                    System.out.println("Received: " + message);

                    output.println("Welcome Client");

                    System.out.println("Reply sent to client.");
                    System.out.println("Connection Closed");

                } catch (IOException e) {
                    System.out.println("Client communication error: "
                            + e.getMessage());
                }
            }

        } catch (BindException e) {
            System.out.println("Error: Port " + port + " is already in use.");

        } catch (IOException e) {
            System.out.println("Server error: " + e.getMessage());
        }
    }
}
