package factorymethod;

public class Server implements Computer {
    @Override
    public void displayInfo() {
        System.out.println("Server: high-performance computer for data processing");
    }
}
