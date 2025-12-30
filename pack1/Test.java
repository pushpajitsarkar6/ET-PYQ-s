package pack1;
import pack2.*;
public class Test {
    public static void main(String[] args) {
        Vehicle myVehicle = new Car();
        System.out.println(myVehicle.speed(80));   // LINE 1
        System.out.println(myVehicle.fuel(50));    // LINE 2
        //System.out.println(myVehicle.capacity(5)); // LINE 3            Answer : Only LINE 3 generates compilation error.
    }
}
