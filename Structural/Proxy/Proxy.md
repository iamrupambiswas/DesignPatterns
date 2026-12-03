# Proxy

> **In one line:** a stand-in that controls access to the real object.

## Real-life story
A security guard stands before the office. You reach the office only if the guard allows it.

## The problem
```java
UserService service = new UserRealService();
service.removeUser("new_user"); // no permission check
```
Putting checks in the real service mixes security with its main job.

## The fix
| Role | In your code |
|---|---|
| Shared interface | `UserService` |
| Real object | `UserRealService` |
| Stand-in | `UserProxyService` |

## Code: protection proxy
```java
// UserService.java
public interface UserService {
    void addUser(String user);

    void removeUser(String user);

    boolean hasAccess(String user);
}

// UserRealService.java
public class UserRealService implements UserService {
    @Override
    public void addUser(String user) {
        System.out.println("User added: " + user);
    }

    @Override
    public void removeUser(String user) {
        System.out.println("User removed: " + user);
    }

    @Override
    public boolean hasAccess(String user) {
        // Implement access control logic here
        return "admin".equals(user); // Example: only admin has access
    }
    
}

// UserProxyService.java
public class UserProxyService implements UserService {
    private UserService userRealService;
    private String currentUser;

    public UserProxyService(UserService userService, String currentUser) {
        this.userRealService = userService;
        this.currentUser = currentUser;
    }

    @Override
    public void addUser(String user) {
        if (hasAccess(currentUser)) {
            userRealService.addUser(user);
        } else {
            System.out.println("Access denied for adding user: " + currentUser);
        }
    }

    @Override
    public void removeUser(String user) {
        if (hasAccess(currentUser)) {
            userRealService.removeUser(user);
        } else {
            System.out.println("Access denied for removing user: " + currentUser);
        }
    }

    @Override
    public boolean hasAccess(String user) {
        return userRealService.hasAccess(user);
    }
    
}

// Main.java
public class Main {
    public static void main(String[] args) {
        UserService userRealService = new UserRealService();
        String currentUser = "user"; // Change this to test access control
        UserService userProxyService = new UserProxyService(userRealService, currentUser);
        userProxyService.addUser("new_user");
        userProxyService.removeUser("new_user");
    }
}
```
Run it from the repo root:
```bash
javac -sourcepath . -d /tmp/dp Structural/Proxy/UserManagement/*.java && java -cp /tmp/dp Structural.Proxy.UserManagement.Main
```
Output:
```text
Access denied for adding user: user
Access denied for removing user: user
```

Change `currentUser` to `"admin"` and both actions are allowed.

## Second example: lazy loading
The big image is loaded only when first shown.

```java
// ProxyImage.java
public class ProxyImage implements Image {
    private RealImage realImage;
    private String fileName;

    public ProxyImage(String fileName) {
        this.fileName = fileName;
    }

    @Override 
    public void display() {
        if (realImage == null) {
            realImage = new RealImage(fileName);
        }
        realImage.display();
    }
}

// Main.java
public class Main {
    public static void main(String[] args) {
        Image image = new ProxyImage("test_10mb.jpg");
        image.display();
        System.out.println("");
        image.display();
    }
}
```
Run it from the repo root:
```bash
javac -sourcepath . -d /tmp/dp Structural/Proxy/Image/*.java && java -cp /tmp/dp Structural.Proxy.Image.Main
```
Output:
```text
Loading test_10mb.jpg
Displaying test_10mb.jpg

Displaying test_10mb.jpg
```

"Loading" appears only once.

## Kinds of proxy
| Kind | What it does |
|---|---|
| Protection | Checks permission |
| Virtual | Creates a heavy object only when needed |
| Caching | Remembers answers |
| Remote | Stands in for an object on another machine |

## In Java and Spring
- Java: `java.lang.reflect.Proxy` creates proxies while the app runs.
- Spring uses proxies for `@Transactional`, `@Async`, and `@Cacheable`.
- Hibernate uses proxies for lazy loading.

## When to use it
- **Use it** for permission checks, lazy loading, caching, or remote calls.
- **Avoid it** when the extra layer does nothing useful.

## Remember
- The proxy and real object share an interface, so callers do not change.
- `ProxyImage` is not safe for many threads: two may load the image together.
- **Spring trap:** calling `this.save()` inside the same bean skips the proxy, so `@Transactional` on `save()` is not applied.

## Interview questions
**Proxy or Decorator?** Proxy controls access. Decorator adds features. Their code can look the same; the purpose differs.

**JDK proxy or CGLIB?** A JDK proxy needs an interface. CGLIB makes a subclass, so it cannot override `final` methods. Spring Boot uses class-based proxies by default.

**Why can `@Transactional` fail to work?** Common reasons: the method was called from inside the same object, or it is private or final.
