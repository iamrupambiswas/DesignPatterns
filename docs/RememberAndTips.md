# Remember and tips

Read this page the night before an interview.

## One line each
| Pattern | Remember | Example here |
|---|---|---|
| Singleton | One object | `CacheService` |
| Factory Method | Subclass creates | `ImportJob` |
| Abstract Factory | Matching family | `CloudFactory` |
| Builder | Step by step | `DatabaseConfig` |
| Prototype | Copy | `Soldier` |
| Adapter | Make it fit | `PaymentAdapter` |
| Bridge | Two sides grow separately | `Remote` + `Device` |
| Composite | Tree | `Folder` |
| Decorator | Wrap to add | `MilkDecorator` |
| Facade | One easy door | `OrderFacade` |
| Flyweight | Share memory | `TreeType` |
| Proxy | Control access | `UserProxyService` |
| Chain of Responsibility | Pass it on | `Approver` |
| Command | Action as object | `LightOnCommand` |
| Interpreter | Tiny language | `AddExpression` |
| Iterator | Next item | `PlaylistIterator` |
| Mediator | Talk through the middle | `GroupChat` |
| Memento | Save and restore | `EditorMemento` |
| Observer | Tell everyone | `OrderService` |
| State | Status changes behavior | `OrderState` |
| Strategy | Swap the way | `PaymentStrategy` |
| Template Method | Fixed recipe | `HotBeverage` |
| Visitor | New operation from outside | `TaxVisitor` |

## Words that give it away
| You hear | Think |
|---|---|
| "Undo" | Command or Memento |
| "Many optional fields" | Builder |
| "Old or outside library" | Adapter |
| "Notify" | Observer |
| "Different ways to..." | Strategy |
| "Status", "after it ships" | State |
| "Folder", "menu", "tree" | Composite |
| "Millions of objects" | Flyweight |
| "Cache", "permission", "load later" | Proxy |
| "Approval levels", "filters" | Chain of Responsibility |

## Traps to remember
1. Simple Factory is **not** one of the 23 classic patterns.
2. Double-checked Singleton needs **`volatile`**.
3. One Spring singleton is per **container**. Its changing data is not automatically thread-safe.
4. Spring's `prototype` scope makes a **new** bean. It does not copy one.
5. `this.method()` skips a Spring proxy.
6. Shared Flyweight data must not change.
7. A shallow copy shares inner objects.
8. An Observer that never unsubscribes can waste memory.
9. A chain needs a clear ending.
10. Decorator order can matter.
11. Facades and mediators can become god classes.

## Study tips
- Learn the **problem** before the pattern.
- Say each pattern in one line, then draw it with boxes and arrows.
- Delete a solution and write it again from memory.
- Change the example. Add a Cash payment or Azure cloud. Notice which files change.
- Study similar patterns together.
- Revise after 1 day, 3 days, and 1 week.

## Interview tips
- Start simple. Add a pattern only when you can name the problem it solves.
- Use your real project if you have one. Never invent experience.
- Always name one weakness.
- Compare with a similar pattern before they ask.
- If you forget a pattern's name, explain the idea. The thinking matters too.

## Common mistakes
- Forcing a pattern into simple code
- Memorizing diagrams without knowing why
- Calling every wrapper a Decorator
- Using Singleton as a global variable
- Saying patterns have no cost
