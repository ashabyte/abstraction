//Interface
interface Rechargeable {
    void recharge();
}

//Class yang mengimplementasikan interface
class PowerBank implements Rechargeable {
    @Override
    public void recharge() {
        System.out.println("PowerBank is charging...");
    }
}

//Main class
public class Interface {
    public static void main(String[] args) {
        PowerBank myPowerBank = new PowerBank();
        myPowerBank.recharge(); //Output: PowerBank is charging...
    }
}