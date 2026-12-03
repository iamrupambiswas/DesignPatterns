# Interview questions

Each pattern note has its own questions. This page has general ones and practice designs. Try to answer before opening an answer.

## Common questions

<details><summary>1. What is a design pattern?</summary>

A known way to solve a common design problem. It is an idea to adapt, not code to paste.
</details>

<details><summary>2. What are the three types?</summary>

Creational (create objects), Structural (connect objects), and Behavioral (how objects work together).
</details>

<details><summary>3. Which patterns have you used?</summary>

Pick two you know well. For each say: the problem, why this pattern, and one weakness. For example: "We had many payment types, so I used Strategy. Adding one no longer changed the service. The cost was more small classes." Use your own true story.
</details>

<details><summary>4. Which patterns does Spring use?</summary>

| Pattern | In Spring |
|---|---|
| Singleton | Default bean scope (per container) |
| Factory | `BeanFactory` |
| Proxy | `@Transactional`, `@Cacheable`, `@Async` |
| Observer | `@EventListener` |
| Template idea | `JdbcTemplate` |
| Strategy | `PasswordEncoder` |
| Adapter | `HandlerAdapter` |
| Chain of Responsibility | `SecurityFilterChain` |
| Builder | `ResponseEntity.status(...).body(...)` |
</details>

<details><summary>5. Which patterns does Java use?</summary>

| Pattern | In Java |
|---|---|
| Singleton | `Runtime.getRuntime()` |
| Builder | `StringBuilder`, `HttpRequest.newBuilder()` |
| Decorator | `BufferedReader` around another reader |
| Adapter | `InputStreamReader` |
| Strategy | `Comparator` |
| Iterator | `Iterator` |
| Flyweight | `Integer.valueOf()` for small numbers |
| Command | `Runnable` |
| Proxy | `java.lang.reflect.Proxy` |
</details>

<details><summary>6. What is SOLID?</summary>

- **S: Single Responsibility.** One reason to change.
- **O: Open/Closed.** Add new code without changing old code. *Strategy helps.*
- **L: Liskov Substitution.** A child must work wherever its parent works.
- **I: Interface Segregation.** Small interfaces are better than one huge one.
- **D: Dependency Inversion.** Depend on an interface, not a real class.
</details>

<details><summary>7. Why prefer composition over inheritance?</summary>

You can swap parts while the program runs, and classes depend less on each other. Strategy, Decorator, and Bridge do this.
</details>

<details><summary>8. How do you remove a long if-else?</summary>

First ask why it exists:
- Different **ways** to do a job: Strategy
- Different **status**: State
- Creating different **objects**: Factory
- A **line of checks**: Chain of Responsibility
</details>

<details><summary>9. When should you not use a pattern?</summary>

When simple code works and no real change is expected. Patterns add classes and make code harder to follow.
</details>

<details><summary>10. What is an anti-pattern?</summary>

A common but harmful choice, such as a god class that does everything.
</details>

<details><summary>11. Why can @Transactional not work?</summary>

Spring uses a proxy. Calling the method from the same object skips it. A private or final method can also cause trouble.
</details>

<details><summary>12. Is Dependency Injection a GoF pattern?</summary>

No. It means giving an object what it needs, instead of letting it create those things.
</details>

<details><summary>13. Are MVC and Repository GoF patterns?</summary>

No. They are useful architecture patterns, but not part of the 23.
</details>

## Say it or code it
Can you write these without help?
1. Thread-safe Singleton: holder and enum
2. Builder with required and optional fields
3. Observer with subscribe and unsubscribe
4. Strategy with three payment types
5. Decorator with two coffee extras
6. Command with undo
7. Order states with illegal moves blocked

## Design practice
For each, say **why** you picked the patterns.

| Build this | Good patterns | Why |
|---|---|---|
| Parking lot | Strategy, Factory | Ways to price; vehicle types |
| Vending machine or ATM | State | Actions depend on status |
| Notification system | Observer, Strategy, Decorator | Events, channels, added channels |
| Payment system | Strategy, Factory, Adapter | Methods, creation, outside providers |
| Food ordering | Observer, State, Strategy | Updates, order status, delivery choice |
| Text editor | Command, Memento, Composite | Undo, saved state, nested content |
| Logger | Chain of Responsibility, Singleton | Log levels, one shared logger |
| Elevator | State, Strategy | Moving/stopped; which lift to send |
| Splitwise | Strategy, Observer | Split types; tell members |
| Chess | Strategy, Command, Memento | Move rules, move history, undo |

## A good way to answer
1. **Problem:** what hurts now?
2. **Pattern:** name it and say it in one line.
3. **Roles:** name the main classes.
4. **Example:** give one real use.
5. **Cost:** name one weakness.
6. **Other choice:** why not a similar pattern?
