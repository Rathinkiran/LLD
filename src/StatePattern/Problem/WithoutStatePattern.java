package StatePattern.Problem;

public class WithoutStatePattern {
    public static void main(String[] args) {
        DirectionService directionService = new DirectionService(TransportationMode.TRAIN);
        directionService.setMode(TransportationMode.TRAIN);

        directionService.getETA();

        System.out.println(directionService.getDirection());
    }
}
