package factorymethod;

public class Desktop implements Computer {
    @Override
    public void displayInfo() {
        System.out.println("Desktop: powerful computer for office or gaming use");
    }
}
