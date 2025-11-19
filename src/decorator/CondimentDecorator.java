package decorator;

import baseComponent.Beverage;

// Tüm süsleyiciler bu sınıftan türeyecek
public abstract class CondimentDecorator extends Beverage {
    public abstract String getDescription();
}