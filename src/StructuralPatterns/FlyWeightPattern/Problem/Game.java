package StructuralPatterns.FlyWeightPattern.Problem;

public class Game {
    public static void main(String[] args) {
        for(int i = 0 ; i < 5 ; i ++)
        {
            Bullet bullet = new Bullet("Red" , i * 10 , i * 12 , 50);
        }

        for(int i = 0 ; i < 5 ; i ++)
        {
            Bullet bullet = new Bullet("Green" , i * 10 , i * 12 , 100);
        }

        /*
        Problems
        Memory Overhead : Every bullet stores redundant data like color
        Performance : Slow performance when bullets are created
        * */
    }
}
