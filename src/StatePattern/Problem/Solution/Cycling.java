package StatePattern.Problem.Solution;

public class Cycling implements TransportationMode{
    @Override
    public int getETA() {
        System.out.println("Calculating ETA for cycling");
        return 9;
    }

    @Override
    public String getDirections() {
        return "Directions for Cycling";
    }
}
