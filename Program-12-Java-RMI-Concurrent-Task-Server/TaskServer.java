
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.rmi.server.UnicastRemoteObject;
import java.rmi.RemoteException;

public class TaskServer extends UnicastRemoteObject
        implements TaskService {

    private static final int PORT = 1099;

    public TaskServer() throws RemoteException {
        super();
    }

    @Override
    public String executeTask(String clientId, int duration)
            throws RemoteException {

        System.out.println(clientId + " started task.");

        long startTime = System.currentTimeMillis();

        try {
            Thread.sleep(duration);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RemoteException("Task interrupted", e);
        }

        long endTime = System.currentTimeMillis();
        long actualTime = endTime - startTime;

        String result = clientId + " completed task in "
                + actualTime + " ms";

        System.out.println(result);

        return result;
    }

    public static void main(String[] args) {

        try {
            Registry registry;

            try {
                registry = LocateRegistry.createRegistry(PORT);
                System.out.println("RMI Registry created on port " + PORT);

            } catch (RemoteException e) {
                registry = LocateRegistry.getRegistry(PORT);
                registry.list();
                System.out.println("Using existing RMI Registry.");
            }

            TaskServer server = new TaskServer();

            registry.rebind("TaskServer", server);

            System.out.println("TaskServer registered successfully.");
            System.out.println("Server is ready for clients.");

        } catch (Exception e) {
            System.out.println("Server Error: " + e.getMessage());
        }
    }
}
