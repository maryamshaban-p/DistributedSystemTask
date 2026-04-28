import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class Server2 {
    public static void main(String[] args) {
        try {
            System.setProperty("java.rmi.server.hostname", "192.168.1.23");
            MatrixService service = new MatrixServiceImpl();

            Registry registry = LocateRegistry.createRegistry(2000);
            registry.rebind("MatrixService2", service);

            System.out.println("Server2 running...");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

