package StructuralPatterns.FlyWeightPattern.Solution;


//FlyWeight class
public class BulletType {
    private String color; //Intrinsic Property

    public BulletType(String color)
    {
        this.color = color;
        System.out.println("Creating bulletType with color " +color);
    }


}
