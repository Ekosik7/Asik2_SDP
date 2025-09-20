package abstractmethod;
public class main {
    public static void main(String[] args) {
        ComputerFactory gamingFactory = new GamingComputerFactory();
        Laptop gamingLaptop = gamingFactory.createLaptop();
        Desktop gamingDesktop = gamingFactory.createDesktop();
        gamingLaptop.displayInfo();
        gamingDesktop.displayInfo();

        ComputerFactory officeFactory = new OfficeComputerFactory();
        Laptop officeLaptop = officeFactory.createLaptop();
        Desktop officeDesktop = officeFactory.createDesktop();
        officeLaptop.displayInfo();
        officeDesktop.displayInfo();
    }
}
