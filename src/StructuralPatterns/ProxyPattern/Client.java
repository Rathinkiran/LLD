package StructuralPatterns.ProxyPattern;

public class Client {
    public static void main(String[] args) {
        Image img = new RealImage("dog.png");
        Image img2 = new RealImage("dog.png");

        /*
        Everytime when we just initialize a RealImage object - we are lodaing the object from
        disk which is a expensive operation so to avoid that

        what we will do is  : 1.Lazy loading (we'll load the image only when we need to display it)
                              2.caching
        * */
    }
}
