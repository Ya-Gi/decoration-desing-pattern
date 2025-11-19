package baseComponent;

// Tüm içeceklerin ortak interface'i
public abstract class Beverage {
    public void setDescription(String description) {
        this.description = description;
    }
     String description = "Unknown Beverage";

    public String getDescription() {
        return description;
    }

    public abstract double cost();
}