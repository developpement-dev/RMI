import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

public class HelloServiceImpl extends UnicastRemoteObject implements HelloService {
    protected  HelloServiceImpl() throws RemoteException {
        super();
    }
    public String sayHello() throws RemoteException{
        return "bonjour depuis le serveur!";
    }

}
