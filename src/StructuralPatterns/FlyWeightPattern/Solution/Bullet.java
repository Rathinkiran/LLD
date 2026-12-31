package StructuralPatterns.FlyWeightPattern.Solution;

public class Bullet {
    private BulletType type; //Intrinsic property shared by all

    private int x , y; //Extrinsic property unique to each

    private int velocity;

    public Bullet(String color , int x , int y , int velocity)
    {
        this.type = BulletTypeFactory.getBulletType(color); //place we will save a lot of memory
        this.x = x;
        this.y = y;
        this.velocity = velocity;
        System.out.println("Creating bullet at (" + x + ", " + y + ") with velocity " + velocity);
    }

    public void display()
    {
        System.out.println("Bullet at (" + x + ", " + y + ") moving at velocity " + velocity);
    }
}
