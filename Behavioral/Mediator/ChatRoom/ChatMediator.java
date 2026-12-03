package Behavioral.Mediator.ChatRoom;

public interface ChatMediator {
    void join(User user);
    void sendMessage(String message, User sender);
}
