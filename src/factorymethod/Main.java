package factorymethod;

public class Main {
    public static void main(String[] args) {
        Computer laptop = ComputerFactory.createComputer("laptop");
        Computer desktop = ComputerFactory.createComputer("desktop");
        Computer server = ComputerFactory.createComputer("server");

        laptop.displayInfo();
        desktop.displayInfo();
        server.displayInfo();
    }
}
