package concreteComponent;

import baseComponent.Beverage;

public class HouseBlend extends Beverage {
    public HouseBlend() {
        setDescription("HouseBlend");
    }

    public double cost() {
        return 0.89;
    }
}