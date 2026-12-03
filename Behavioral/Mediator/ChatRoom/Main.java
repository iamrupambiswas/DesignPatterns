package Behavioral.Mediator.ChatRoom;

public class Main {
    public static void main(String[] args) {
        ChatMediator group = new GroupChat();

        User asha = new User("Asha", group);
        User ravi = new User("Ravi", group);
        User meera = new User("Meera", group);

        group.join(asha);
        group.join(ravi);
        group.join(meera);

        asha.send("Movie tonight?");
        ravi.send("I am in!");
    }
}
