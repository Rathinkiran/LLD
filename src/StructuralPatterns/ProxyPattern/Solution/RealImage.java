package StructuralPatterns.ProxyPattern.Solution;

public class RealImage implements Image{
    public String filename;

    public RealImage(String filename)
    {
        this.filename = filename;
        loadImageFromDisk(); //Expensive operation
    }

    private void loadImageFromDisk()
    {
        System.out.println("loading image from " + filename);
    }

    public void display()
    {
        System.out.println("Displaying: " +filename);
    }
}
