package StructuralPatterns.FlyWeightPattern.Solution;

import StructuralPatterns.FlyWeightPattern.Problem.Bullet;

public class Game {
    public static void main(String[] args) {
        for(int i = 0 ; i < 5 ; i ++)
        {
            StructuralPatterns.FlyWeightPattern.Problem.Bullet bullet = new StructuralPatterns.FlyWeightPattern.Problem.Bullet("Red" , i * 10 , i * 12 , 50);
        }

        for(int i = 0 ; i < 5 ; i ++)
        {
            StructuralPatterns.FlyWeightPattern.Problem.Bullet bullet = new Bullet("Green" , i * 10 , i * 12 , 100);
        }

        /*
        Problems
        Memory Overhead : Every bullet stores redundant data like color
        Performance : Slow performance when bullets are created
        * */
    }
}
