package Car;

import java.util.Scanner;

import CarParts.Engine;
import CarParts.Wheels;
import CarParts.Battery;
import Car.exceptions.InvalidCarOptionsException;


public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            // Engine
            System.out.print("Enter engine horsepower: ");
            int horsepower = scanner.nextInt();
            scanner.nextLine(); // consume newline  

            System.out.print("Enter engine type: ");
            String type = scanner.nextLine();

            Engine engine = new Engine(horsepower, type);

            // Wheels
            System.out.print("Enter how many wheels: ");
            int wheelCount = scanner.nextInt();

            Wheels[] wheels = new Wheels[wheelCount];
            for (int i = 0; i < wheelCount; i++) {
                System.out.print("Enter wheel " + (i + 1) + ":");

                System.out.print("Enter wheel size: ");
                double size = scanner.nextDouble();

                System.out.print("Enter wheel pressure: ");
                double pressure = scanner.nextDouble();

                wheels[i] = new Wheels(size, pressure); 
    }
    
    // Battery 
            System.out.print("Enter battery capacity (Ah): ");
            int capacity = scanner.nextInt();

            Battery battery = new Battery(capacity);

            // Driver
            scanner.nextLine(); // consume newline
            System.out.print("Enter driver name: ");
            String driverName = scanner.nextLine();

            Driver driver = new Driver(driverName);

            // Create Car
            Car car = new Car(engine, wheels, battery, driver);
            System.out.println(car);

        } catch (InvalidCarOptionsException | IllegalArgumentException e) {
            System.err.println("Error creating car: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }
}
