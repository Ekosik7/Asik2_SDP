package abstractmethod;
public class GamingComputerFactory implements ComputerFactory {
    public Laptop createLaptop() {
        return new GamingLaptop();
    }
    public Desktop createDesktop() {
        return new GamingDesktop();
    }
}
