# Builder

> **In one line:** build an object step by step, choosing only the options you need.

## Real-life story
At a sandwich shop you must choose the bread. Cheese, sauce, and salad are optional. You say what you want, then get the finished sandwich.

## The problem
```java
new DatabaseConfig("localhost", 3306, null, null, "Employee");
```
What are the two `null` values? A long list is hard to read and easy to mix up. Setters are readable, but the object can be used while only half ready.

## The fix
1. The main class has a `private` constructor and `final` fields.
2. A nested `Builder` collects the values.
3. **Required** values go in the builder's constructor.
4. **Optional** values have methods that `return this`, so calls can be chained.
5. `build()` makes the final object.

## Code
```java
// DatabaseConfig.java
public class DatabaseConfig {
    private final String host;
    private final int port;
    private final String userName;
    private final String password;
    private final String database;

    private DatabaseConfig(Builder builder) {
        this.host = builder.host;
        this.port = builder.port;
        this.userName = builder.userName;
        this.password = builder.password;
        this.database = builder.database;
    }

    public static class Builder {
        private final String host;
        private final int port;
        private String userName = "root";
        private String password = "root";
        private String database = "";

        public Builder(String host, int port) {
            this.host = host;
            this.port = port;
        }

        public Builder setUserName(String userName) {
            this.userName = userName;
            return this;
        }

        public Builder setPassword(String password) {
            this.password = password;
            return this;
        }

        public Builder setDatabase(String database) {
            this.database = database;
            return this;
        }

        public DatabaseConfig build() {
            return new DatabaseConfig(this);
        }
    }

    // password is left out on purpose: never print secrets
    @Override
    public String toString() {
        return "DatabaseConfig{host=" + host + ", port=" + port
            + ", userName=" + userName + ", database=" + database + "}";
    }
}

// Main.java
public class Main {
    public static void main(String args[]) {

        DatabaseConfig db = new DatabaseConfig.Builder("localhost", 3306)
            .setDatabase("Employee")
            .build();
        System.out.print(db);
    }
}
```
Run it from the repo root:
```bash
javac -sourcepath . -d /tmp/dp Creational/Builder/*.java && java -cp /tmp/dp Creational.Builder.Main
```
Output:
```text
DatabaseConfig{host=localhost, port=3306, userName=root, database=Employee}
```

`HttpRequest.java` follows the same shape: URL and method are required; body and timeout are optional. `User.java` is simpler: all its fields are optional and not `final`.

## In Java and Spring
- Java: `StringBuilder`, `HttpRequest.newBuilder()`, and `Stream.builder()`.
- Spring: `ResponseEntity.status(201).header(...).body(...)` and `UriComponentsBuilder`.
- Lombok's `@Builder` writes the code for you.

## When to use it
- **Use it** when there are about four or more fields and many are optional.
- **Avoid it** for two or three clear fields. Use a constructor or a `record`.

## Remember
- `build()` is the best place to check that values are valid.
- Final fields with no setters help make the result safe to share.
- Real apps should not default to `root`/`root` passwords. Yours is only for learning.
- `toString()` leaves out the password, because logs should never contain secrets.

## Interview questions
**What problem does it solve?** Too many constructors, called "telescoping constructors," and half-built objects.

**Why is the Builder `static`?** You need it before the outer object exists.

**Why is the constructor `private`?** So the object can only come from `build()`.

**Builder or Factory?** Factory answers **which** object. Builder answers **how** to put one object together.

**What is a Director?** An optional class that stores common build recipes.

**Is the Builder thread-safe?** Usually not. The finished immutable object is.
