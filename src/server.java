import java.io.IOException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class server  {
    public static void main(String[] args) throws Exception {
        Registry registry = LocateRegistry.createRegistry(1099);
        registry.bind("HelloService", new HelloServiceImpl());
        registry.bind("CalcultorService", new CalculatorServiceImpl());
        System.out.println("server ready");

    }

}
