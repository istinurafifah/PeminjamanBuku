import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class client {
    public static void main(String[] args) {
        try {
            Registry reg = LocateRegistry.getRegistry("localhost");
            perpus stub = (perpus) reg.lookup("PerpusService");
            String pesan = stub.pinjam("Belajar Java Dasar");
            System.out.println("Dari server: " + pesan);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
 
