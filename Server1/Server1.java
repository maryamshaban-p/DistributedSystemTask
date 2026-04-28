import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class Server1 {
    public static void main(String[] args) {
        try {
            System.setProperty("java.rmi.server.hostname", "192.168.1.16");
            MatrixService service = new MatrixServiceImpl();

            Registry registry = LocateRegistry.createRegistry(1099);
            registry.rebind("MatrixService1", service);

            System.out.println("Server1 running...");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}


