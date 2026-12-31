package StructuralPatterns.ProxyPattern.Solution;

public class Client {
    public static void main(String[] args) {
        Image img = new ProxyImage("dog.png");
        Image img2 = new ProxyImage("dog.png");

        /*
        Everytime when we just initialize a RealImage object - we are lodaing the object from
        disk which is a expensive operation so to avoid that

        what we will do is  : 1.Lazy loading (we'll load the image only when we need to display it)
                              2.caching
        * */
        img.display();//This gets initialized and loaded from disk , since calling it for 1st time
        img2.display();//we already loaded from disk , so we just display it here
    }
}
