package StructuralPatterns.DecoratorPattern.Problem;

public class CheesePizza extends BasicPizza{
    public String getDescription() {
        return super.getDescription() + " , Cheese";
    }

    public double getCost() {
        return super.getCost() + 2.00;
    }
}
