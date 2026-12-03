package Behavioral.Mediator.ChatRoom;

public class User {

    private final String name;
    private final ChatMediator chat;

    public User(String name, ChatMediator chat) {
        this.name = name;
        this.chat = chat;
    }

    public String getName() {
        return name;
    }

    public void send(String message) {
        System.out.println(name + " sends: " + message);
        chat.sendMessage(message, this);
    }

    public void receive(String message, String from) {
        System.out.println(name + " got from " + from + ": " + message);
    }
}
