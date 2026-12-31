package MediatorPattern;

class User {
    private String name;

    public User(String name)
    {
        this.name = name;
    }
    public String getName()
    {
        return name;
    }

    public void sendMessage(String msg , User recipient)
    {
        System.out.println(this.name + "Sending msg " +msg + "to" + recipient.name);
    }
}
public class WithoutMediatorPattern {
    public static void main(String[] args) {
        User rahul = new User("rahul");
        User amit = new User("Amit");
        User neha = new User("Neha");

        rahul.sendMessage("Hi , how r u" , amit);
        rahul.sendMessage("Hello , how r u" , neha);
    }


}
