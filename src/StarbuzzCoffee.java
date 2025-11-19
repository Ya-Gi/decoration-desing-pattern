import baseComponent.Beverage;
import concreteComponent.Espresso;
import concreteComponent.HouseBlend;
import concreteDecorator.Mocha;
import concreteDecorator.Whip;

void main() {
    Beverage beverage = new Espresso();
    IO.println(beverage.getDescription()
            + " $" + beverage.cost());

    Beverage beverage2 = new HouseBlend();
    beverage2 = new Mocha(beverage2);
    beverage2 = new Whip(beverage2);

    IO.println(beverage2.getDescription());
    IO.println(beverage2.cost());
}