package CreationalPatterns.FactoryPattern.Problem.Solution;

import CreationalPatterns.FactoryPattern.Problem.Bike;
import CreationalPatterns.FactoryPattern.Problem.Car;
import CreationalPatterns.FactoryPattern.Problem.Solution.Transport;

public class TransportService {
    public static void main(String[] args) {
       Transport vehicle = TransportFactory.createTransport("car");
       vehicle.deliver();
    }
}
