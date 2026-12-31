package StructuralPatterns.DecoratorPattern.Solution;

public class MushroomDecorator extends PizzaDecorator{
    public MushroomDecorator(Pizza decoratedPizza) {
        super(decoratedPizza);
    }

    @Override
    public String getDescription() {
        return decoratedPizza.getDescription() + ", Mushroom";
    }

    @Override
    public double getCost() {
        return decoratedPizza.getCost() + 2.00;
    }
}
