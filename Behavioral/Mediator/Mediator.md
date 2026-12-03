# Mediator

> **In one line:** objects talk through one middle person, not directly to each other.

## Real-life story
Planes talk to the control tower. They do not all call each other to decide who lands.

## The problem
With 10 users connected directly, each must know 9 others. That makes 45 two-way links, and each new user adds more.

## The fix
| Role | In your code |
|---|---|
| Mediator | `ChatMediator` |
| Real mediator | `GroupChat` |
| Members (colleagues) | `User` |

Each user knows only the chat.

## Code
```java
// ChatMediator.java
public interface ChatMediator {
    void join(User user);
    void sendMessage(String message, User sender);
}

// GroupChat.java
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

// User.java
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

// Main.java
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
```
Run it from the repo root:
```bash
javac -sourcepath . -d /tmp/dp Behavioral/Mediator/ChatRoom/*.java && java -cp /tmp/dp Behavioral.Mediator.ChatRoom.Main
```
Output:
```text
Asha sends: Movie tonight?
Ravi got from Asha: Movie tonight?
Meera got from Asha: Movie tonight?
Ravi sends: I am in!
Asha got from Ravi: I am in!
Meera got from Ravi: I am in!
```

## In Java and Spring
- Java: `ExecutorService` is often given as an example: it stands between code that sends tasks and worker threads.
- Spring MVC: `DispatcherServlet` coordinates controllers and views. It is mainly a Front Controller, but plays a similar role.

## When to use it
- **Use it** when many objects depend on each other in messy ways.
- **Avoid it** when only two objects talk.

## Remember
- Many-to-many links become many-to-one.
- Keep rules about **working together** in the mediator, not all the app's rules.

## Interview questions
**Mediator or Observer?** Mediator controls how members work together. Observer tells listeners about an event. A mediator may use Observer inside.

**Mediator or Facade?** Members know a mediator and talk back to it. A facade's inner classes do not know the facade.

**What is its weakness?** It can become a huge class.
