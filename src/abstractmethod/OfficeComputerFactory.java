package abstractmethod;
public class OfficeComputerFactory implements ComputerFactory {
    public Laptop createLaptop() {
        return new OfficeLaptop();
    }
    public Desktop createDesktop() {
        return new OfficeDesktop();
    }
}
