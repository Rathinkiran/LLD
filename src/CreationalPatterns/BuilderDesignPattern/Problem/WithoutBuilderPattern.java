package CreationalPatterns.BuilderDesignPattern.Problem;

public class WithoutBuilderPattern {
    public static void main(String[] args) {
        House house = new House("Concrete" , "Wood" , "Shingles" , true , false);
        System.out.println(house);
        /*
        House house2 = new House("Concrete" , "Wood" , "Shingles");
        Constructor Explosion -> Too Many Constructor
        this is where builder pattern comes into picture
        * */
    }
}
