import java.io.IOException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class Client {
    public static void main(String[] args) throws Exception {
        Registry registry = LocateRegistry.getRegistry("localhost",1099);
        HelloService service = (HelloService) registry.lookup("HelloService");

        CalculatorService serviceCalc = (CalculatorService) registry.lookup("CalculatorService");
        double result = serviceCalc.add(1, 2);

        String response = service.sayHello();
        System.out.println("Reponse du serveur :"+ response);
        System.out.println("Addition :"+ result);
    }
}
