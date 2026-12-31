package CreationalPatterns.FactoryPattern.Problem;

public class TransportService {
    public static void main(String[] args) {
        //Directly create objects
        Transport car = new Car();

        Transport bike = new Bike();

        car.deliver();
        bike.deliver();
        //here if we add a new type of Vehicle , shld modify client code that is this file and
        // violation of Open/Close principle
    }
}
