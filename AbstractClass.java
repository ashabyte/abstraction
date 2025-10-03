//Abstract class
abstract class ElectronicDevice {
    String brand;

    ElectronicDevice(String brand) {
        this.brand = brand;
    }

//Abstract method
    abstract void turnOn();

//Non-abstract method
    void showBrand() {
        System.out.println("Brand: " + brand);
    }
}

//Subclass
class Laptop extends ElectronicDevice {

    Laptop(String brand) {
        super(brand);
    }

    @Override
    void turnOn() {
        System.out.println("Laptop is now ON.");
    }
}

// Main class
public class AbstractClass {
    public static void main(String[] args) {
        Laptop myLaptop = new Laptop("Toshiba");
        myLaptop.showBrand();//Output: Brand:Toshiba
        myLaptop.turnOn();//Output: Laptop is now ON.
    }
}