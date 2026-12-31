package StatePattern.Problem.Solution;

public class DirectionService {
    TransportationMode transportationMode;

    DirectionService(TransportationMode transportationMode)
    {
        this.transportationMode = transportationMode;
    }

    public void setTransportationMode(TransportationMode mode)
    {
        this.transportationMode = mode;
    }

    public int getETA()
    {
        return transportationMode.getETA();
    }

    public String getDirection()
    {
        return transportationMode.getDirections();
    }
}
