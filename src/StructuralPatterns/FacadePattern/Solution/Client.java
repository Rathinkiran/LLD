package StructuralPatterns.FacadePattern.Solution;

public class Client {
    public static void main(String[] args) {
       APIGateway apiGateway = new APIGateway();
       String res = apiGateway.getFullOrderDetails("123" , "456" , "789");
        System.out.println(res);
    }
}
