package CarParts;

/**
 * Represents Car Wheels.
 */
public class Wheels {

    private double size; // diameter inches
    private double Presure; // PSI

    // wheel size > 0, pressure ≥ 0

    public Wheels(double size, double Presure) {
        setSize(size);
        setPresure(Presure);
    }

    public double getSize() {
        return size;
    }

    public void setSize(double size) {
        if (size ≤ 0) {
            throw new IllegalArgumentException("Wheel size must be greater than zero");
        }
        this.size = size;
    }
    public double getPresure() {
        return Presure;
    }

    public void setPresure(double Presure) {
        if (Presure < 0) {
            throw new IllegalArgumentException("Tire pressure cannot be negative");
        }
        this.Presure = Presure;
    }

    @Override
    public String toString() {
        return "Wheel (size=" + size + ", pressure=" + Presure + ")";
}

