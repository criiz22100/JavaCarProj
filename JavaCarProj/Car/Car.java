package Car;

import CarParts.Engine;
import CarParts.Wheels;
import CarParts.Battery;
import Car.exceptions.InvalidCarOptionsException;

/** 
 * Represents a Car.
 */
public class Car {
    private Engine engine;
    private Wheels[] wheels;
    private Battery battery;
    private Driver driver;

    // engine = not null, wheels not null or empty 

    public Car(Engine engine, Wheels[] wheels, Battery battery, Driver driver) throws InvalidCarOptionsException {
    }

    this.engine = engine;
    this.wheels = wheels;
    this.battery = battery;
    this.driver = driver;
}

@Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Car:\n");
        sb.append(" Engine: ").append(engine).append("\n");
        sb.append(" Battery: ").append(battery).append("\n");
        sb.append(" Driver: ").append(driver.getName()).append("\n");
        sb.append(" Wheels:\n");
        for (Wheels wheel : wheels) {
            sb.append(" -").append(wheel).append("\n");
        }

        return sb.toString();
    }
}   
