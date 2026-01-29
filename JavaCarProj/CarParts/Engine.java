package CarParts;

/** 
 * Represents Car Engine.
 */

public class Engine {
    private int Horsepower;
    private String type;

  // Engine Horsepower > 0, not empty, positive number
  
    public Engine(int Horsepower, String type) {e
        setHorsepower(Horsepower);
        setType(type);      
    }  

    public int getHorsepower() {
        return Horsepower;
    }

    public void setHorsepower(int Horsepower) {
        if (Horsepower ≤ 0) {
            throw new IllegalArgumentException("Horsepower must be positive");
        }
        this.Horsepower = Horsepower;
    }
   
    public String getType() {
        return type;
    }

    public void setHorsepower 

    public void setType(String type) {
        if (type == null || type.isEmpty()) {
            throw new IllegalArgumentException("Engine type cannot be empty or null");
        }
        this.type = type;
    }

    @Override
    public String toString() {
        return Horsepower + " HP " + type;
    }

}

