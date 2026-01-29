package Car;

public class Driver {
    
    private String name;    

    // name not empty
    public Driver(String name) {
        setName(name);        
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("Driver name cannot be empty");
        }
        this.name = name;
    }

}
