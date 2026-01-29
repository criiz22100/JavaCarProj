package CarParts;

public class Battery {
    private int capacity; // in amp hours (Ah)

    // capacity > 0

    public Battery(int capacity) {
        setCapacity(capacity);
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        if (capacity ≤ 0) {
            throw new IllegalArgumentException("Battery capacity must be positive");
        }
        this.capacity = capacity;
    }

    @Override
    public String toString() {
        return capacity + " Ah Battery";
    }
}