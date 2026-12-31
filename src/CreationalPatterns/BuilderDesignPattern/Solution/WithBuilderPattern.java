package CreationalPatterns.BuilderDesignPattern.Solution;

public class WithBuilderPattern {
    public static void main(String[] args) {
        House house = new House.HouseBuilder("concrete" , "wood", "attique")
                .setGarage(false)
                .setGarden(true)
                .setSwimmingPool(true).build();

        System.out.println(house);
    }
}
