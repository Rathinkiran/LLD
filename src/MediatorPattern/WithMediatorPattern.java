package MediatorPattern;

import java.util.ArrayList;
import java.util.List;

interface ChatMediator {
    void sendMessage(String msg , ChatUser sender);

    void adduser(ChatUser user);
}

class ChatRoom implements ChatMediator {
    private List<ChatUser> users;

    public ChatRoom()
    {
        users = new ArrayList<>();
    }

    @Override
    public void sendMessage(String msg, ChatUser sender)
    {
        for(ChatUser user : users)
        {
//            if(!user.getName().equals(sender.getName()))
//            {
//                System.out.println(sender.getName() + "sending message " +msg+ "to " + user.getName());
//            }
            if(user != sender)
             user.recieveMessage(msg , sender);
        }

    }


    @Override
    public void adduser(ChatUser user)
    {
        users.add(user);
    }
}

class ChatUser {
    private String name;
    private ChatMediator mediator;

    public ChatUser(String name , ChatMediator mediator)
    {
        this.name = name;
        this.mediator = mediator;
    }
    public String getName()
    {
        return name;
    }

    public void sendMessage(String msg)
    {
        System.out.println(this.name +  " Sending a message to Everyone");
        mediator.sendMessage(msg , this);
    }

    public void recieveMessage(String msg , ChatUser sender)
    {
        System.out.println(this.name + " recieved msg " +msg + " from " + sender.getName());
    }


}
public class WithMediatorPattern {
    public static void main(String[] args) {
        ChatMediator chatRoom = new ChatRoom();
        ChatUser rahul = new ChatUser("rahul" , chatRoom);
        ChatUser amit = new ChatUser("Amit" , chatRoom);
        ChatUser neha = new ChatUser("Neha" , chatRoom);

        chatRoom.adduser(rahul);
        chatRoom.adduser(amit);
        chatRoom.adduser(neha);

        rahul.sendMessage("Hi Everyone");
    }
}
