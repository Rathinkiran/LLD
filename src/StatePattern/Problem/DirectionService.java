package StatePattern.Problem;


enum TransportationMode {
    WALKING , CYCLING , CAR , TRAIN
}
public class DirectionService {
    private TransportationMode mode;

    public DirectionService(TransportationMode mode)
    {
        this.mode = mode;
    }

    public void setMode(TransportationMode mode)
    {
        this.mode = mode;
    }


    //Method to calculate the ETA(Estimated time of arrival) based on transportation modes
    public int getETA()
    {
        switch(mode)
        {
            case WALKING :
                System.out.println("calc ETA for walking 10");
                return 2;
            case CYCLING:
                System.out.println("calc ETA for cycling 5");
                return 5;
            case CAR:
                System.out.println("calc ETA for CAR 8");
                return 8;
            case TRAIN:
                System.out.println("calc ETA for 9");
                return 9;
            default:
                throw new IllegalArgumentException("unknown Mode");
        }
    }


    public String getDirection()
    {
        switch(mode)
        {
            case WALKING:
                return "Directions for WALKING , Head north for 500 meters";
            case CYCLING:
                return "Directions for CYCLING , Head south for 200 meters";
            case CAR:
                return "Directions for CAR , Head west for 100 meters";
            case TRAIN:
                return "Directions for TRAIN , Head south for 800 meters";
            default:
                throw new IllegalArgumentException("unknown Mode");
        }
    }
}
