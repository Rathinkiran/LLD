package StructuralPatterns.DecoratorPattern.Solution;

public class OliveDecorator extends CheeseDecorator{
    public OliveDecorator(Pizza decoratedPizza) {
        super(decoratedPizza);
    }

    public String getDescription()
    {
        return decoratedPizza.getDescription() + ", Olive";
    }

    public double getCost()
    {
        return decoratedPizza.getCost() + 1.00;
    }
}
