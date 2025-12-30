import java.util.*;

class Vehicle {
    String model;
    String fuelType;

    // Constructor to set values
    Vehicle(String model, String fuelType) {
        this.model = model;
        this.fuelType = fuelType;
    }
}

public class qn19 {
    public static void main(String[] args) {
        // Create a list of vehicles
        List<Vehicle> vList = new ArrayList<>();

        vList.add(new Vehicle("Tesla", "Electric"));
        vList.add(new Vehicle("Toyota", null)); // fuelType is missing

        // Loop through every vehicle
        for (Vehicle obj : vList) {

            // Wrap the fuelType in an Optional (safe container)
            Optional<String> optFuel = Optional.ofNullable(obj.fuelType);

            // Only print fuelType if it is NOT null
            optFuel.ifPresent(fuel -> System.out.println(obj.model + " uses: " + fuel));
        }
    }
}
