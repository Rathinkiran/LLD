package StatePattern.Problem.Solution;

public class Walking implements TransportationMode{
    @Override
    public int getETA() {
        System.out.println("Calculating ETA for walking");
        return 10;
    }

    @Override
    public String getDirections() {
        return "Directions for Walking";
    }
}
