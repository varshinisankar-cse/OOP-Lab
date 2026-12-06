
import java.io.*;
import java.net.*;

public class Client {

    public static void main(String[] args) {
        String host = "localhost";
        int port = 5000;

        try (Socket socket = new Socket(host, port);
             PrintWriter output = new PrintWriter(
                     socket.getOutputStream(), true);
             BufferedReader input = new BufferedReader(
                     new InputStreamReader(socket.getInputStream()));
             BufferedReader keyboard = new BufferedReader(
                     new InputStreamReader(System.in))) {

            System.out.println("Connected to Server Successfully");

            System.out.print("Enter message: ");
            String message = keyboard.readLine();

            if (message == null) {
                message = "";
            }

            output.println(message);

            String reply = input.readLine();
            System.out.println("Server Reply: " + reply);

            System.out.println("Client: Socket Closed");

        } catch (UnknownHostException e) {
            System.out.println("Unable to connect: Unknown host");

        } catch (ConnectException e) {
            System.out.println("Unable to connect to the server.");

        } catch (IOException e) {
            System.out.println("Client error: " + e.getMessage());
        }
    }
}
