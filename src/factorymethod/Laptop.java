package factorymethod;

public class Laptop implements Computer {
    @Override
    public void displayInfo() {
        System.out.println("Laptop: portable computer for personal use");
    }
}
