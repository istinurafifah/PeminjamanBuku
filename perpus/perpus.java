import java.rmi.Remote;
import java.rmi.RemoteException;

public interface perpus extends Remote {
    String pinjam(String judul) throws RemoteException;
}
