# Singleton

> **In one line:** a class allows only one object of itself, and everyone shares it.

## Real-life story
A country has one president at a time. Everyone who says "the president" means the same person.

## The problem
```java
CacheService a = new CacheService(); // connects
CacheService b = new CacheService(); // connects again, with separate data
```
Something saved through `a` cannot be found through `b`, and we paid for two connections.

## The fix
1. Make the constructor `private`, so nobody else can call `new`.
2. Keep the only object in a `static` field.
3. Give it out through a `static` method.

## Code
```java
// CacheService.java
public class CacheService {
    private CacheService() {
        System.out.println("Cache service connected!");
    }

    private static final CacheService INSTANCE = new CacheService();

    public static CacheService getInstance() {
        return INSTANCE;
    }

    public <T> void cacheIt(T value) {
        System.out.println("Cached value: " + value);
    }
}

// Main.java
public class Main {
    public static void main(String[] args) {

        CacheService cacheService = CacheService.getInstance();
        cacheService.cacheIt("Rupam Biswas");
    }
}
```
Run it from the repo root:
```bash
javac -d /tmp/dp Creational/SingleTon/*.java && java -cp /tmp/dp Main
```
Output:
```text
Cache service connected!
Cached value: Rupam Biswas
```

`Logger.java` in this folder is a second example built the same way. Calling `Logger.getInstance()` twice gives the same object, so `logger1 == logger2` is `true`.

## Other ways to write it
Your code is **eager**: Java makes the object when the class is first initialized. It is already thread-safe. These versions are not in the folder, but interviewers ask about them.

**Holder (lazy):** the object is made on the first `getInstance()` call.
```java
public class CacheService {
    private CacheService() {}

    private static class Holder {
        private static final CacheService INSTANCE = new CacheService();
    }

    public static CacheService getInstance() {
        return Holder.INSTANCE;
    }
}
```

**Double-checked locking (lazy):** `volatile` is required. Without it, another thread may see a half-built object.
```java
public class CacheService {
    private static volatile CacheService instance;

    private CacheService() {}

    public static CacheService getInstance() {
        if (instance == null) {
            synchronized (CacheService.class) {
                if (instance == null) {
                    instance = new CacheService();
                }
            }
        }
        return instance;
    }
}
```

**Enum (safest):** Java itself protects it from reflection and serialization.
```java
public enum CacheService {
    INSTANCE;

    public <T> void cacheIt(T value) {
        System.out.println("Cached value: " + value);
    }
}
// CacheService.INSTANCE.cacheIt("hello");
```

| Version | Lazy? | Thread-safe? | Pick it when |
|---|---|---|---|
| Eager (yours) | No | Yes | Creating the object is cheap |
| Holder | Yes | Yes | You want lazy loading |
| Double-checked | Yes | Yes, with `volatile` | Mostly for interviews |
| Enum | No | Yes | You want the strongest protection |

## In Java and Spring
- Java: `Runtime.getRuntime()`.
- Spring: beans are singletons by default, meaning one object **per Spring container**.

## When to use it
- **Use it** when the app must share one object, such as a cache or a logger.
- **Avoid it** when you only want easy access to something. It becomes a global variable and makes testing hard.

## Remember
- One Singleton per class loader, not one per computer. Ten servers have ten objects.
- Only one object does not mean its data is thread-safe. Protect any data that changes.
- Reflection, serialization, and cloning can break a normal Singleton.

## Interview questions
**How do you make it thread-safe?** Use eager, holder, double-checked locking with `volatile`, or enum.

**Why check for null twice?** The first check skips the lock once the object exists. The second stops two waiting threads from both creating it.

**How can it be broken?** Reflection can call the private constructor, and deserialization can create another object. Enum blocks both. A normal class can throw from its constructor and add `readResolve()`.

**Singleton or a static class?** A Singleton is an object, so it can implement an interface and be passed around. A static class cannot.

**Why do some people dislike it?** It hides what a class depends on and keeps data alive between tests. Passing the object in (dependency injection) avoids this.
