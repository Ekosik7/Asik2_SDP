package factorymethod;

public class ComputerFactory {
    public static Computer createComputer(String type) {
        switch (type.toLowerCase()) {
            case "laptop": return new Laptop();
            case "desktop": return new Desktop();
            case "server": return new Server();
            default: return null;
        }
    }
}
