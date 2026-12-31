package StatePattern.Problem.Solution;

public class Car implements TransportationMode{
    @Override
    public int getETA() {
        System.out.println("Calculating ETA for Car");
        return 8;
    }

    @Override
    public String getDirections() {
        return "Directions for Car";
    }
}
