package CreationalPatterns.FactoryPattern.Problem.Solution;

import CreationalPatterns.FactoryPattern.Problem.Solution.Transport;

public class Bike implements Transport {
    @Override
    public void deliver() {
        System.out.println("Deliver by Bike");
    }
}
