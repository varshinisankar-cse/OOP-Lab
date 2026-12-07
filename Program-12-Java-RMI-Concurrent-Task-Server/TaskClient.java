
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class TaskClient {

    public static void main(String[] args) {

        String clientId = args.length > 0 ? args[0] : "Client-A";
        int duration = 2000;

        try {
            if (args.length > 1) {
                duration = Integer.parseInt(args[1]);
            }

            if (duration < 0) {
                System.out.println("Invalid task duration.");
                return;
            }

            System.out.println("Client ID: " + clientId);
            System.out.println("Task Duration: " + duration + " ms");

            Registry registry =
                    LocateRegistry.getRegistry("localhost", 1099);

            TaskService service =
                    (TaskService) registry.lookup("TaskServer");

            System.out.println("Connected to RMI Server.");

            String result = service.executeTask(clientId, duration);

            System.out.println("Server Response: " + result);

        } catch (NumberFormatException e) {
            System.out.println("Invalid task duration.");

        } catch (Exception e) {
            System.out.println("Client Error: " + e.getMessage());
        }
    }
}
