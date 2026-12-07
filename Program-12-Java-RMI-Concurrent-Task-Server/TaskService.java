
import java.rmi.Remote;
import java.rmi.RemoteException;

public interface TaskService extends Remote {

    String executeTask(String clientId, int duration)
            throws RemoteException;
}
