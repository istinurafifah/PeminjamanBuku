import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.rmi.server.UnicastRemoteObject;

public class server implements perpus {

    public String pinjam(String judul) {
        return "Buku \"" + judul + "\" berhasil dipinjam!";
    }

    public static void main(String[] args) {
        try {
            server obj = new server();
            perpus stub = (perpus) UnicastRemoteObject.exportObject(obj, 0);
            Registry reg = LocateRegistry.createRegistry(1099);
            reg.rebind("PerpusService", stub);
            System.out.println("Server siap...");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
