package Behavioral.Mediator.ChatRoom;

import java.util.ArrayList;
import java.util.List;

public class GroupChat implements ChatMediator {

    private final List<User> users = new ArrayList<>();

    @Override
    public void join(User user) {
        users.add(user);
    }

    @Override
    public void sendMessage(String message, User sender) {
        for (User user : users) {
            if (user != sender) {
                user.receive(message, sender.getName());
            }
        }
    }
}
