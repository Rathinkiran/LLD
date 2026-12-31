package StatePattern.Problem.Solution;

public class Train implements TransportationMode{
    @Override
    public int getETA() {
        System.out.println("Calculating ETA for Train");
        return 7;
    }

    @Override
    public String getDirections() {
        return "Directions for Train";
    }
}
