# Pattern comparisons

Patterns can have similar code. Compare their **purpose**.

## Pick a pattern quickly
| Your problem | Try |
|---|---|
| Only one object should exist | Singleton |
| Choose which class to create | Factory |
| Create a matching set | Abstract Factory |
| Too many optional fields | Builder |
| Copy an object | Prototype |
| An interface does not fit | Adapter |
| Two things vary separately | Bridge |
| A tree of items | Composite |
| Add optional features | Decorator |
| Make a hard system easy | Facade |
| Too much repeated memory | Flyweight |
| Control access | Proxy |
| Many ways to do one job | Strategy |
| Behavior changes with status | State |
| Tell many listeners | Observer |
| Undo, queue, or log actions | Command |
| Same recipe, some different steps | Template Method |
| Pass along until handled | Chain of Responsibility |
| Walk through items | Iterator |
| Many objects all talk to each other | Mediator |
| Save and restore data | Memento |
| Add operations to stable classes | Visitor |
| A tiny rule language | Interpreter |

## Most-asked pairs

### Strategy and State
| | Strategy | State |
|---|---|---|
| Purpose | Choose how to do a job | Behave by current status |
| Who changes it? | Usually the caller | The state or the object |
| Know each other? | Usually no | Often yes |
| Example | Pay by UPI or card | Placed, shipped, delivered |

**Tip:** you *choose* a payment method. An order *moves through* states.

### Simple Factory, Factory Method, and Abstract Factory
| | Simple Factory | Factory Method | Abstract Factory |
|---|---|---|---|
| Makes | One of several products | One product per subclass | A matching family |
| Choice made by | `if` / `switch` | Subclass | Factory object |
| Example | `DocumentParserFactory` | `ImportJob` | `CloudFactory` |

### Factory and Builder
Factory: **which** vehicle? Builder: **which options** go in this car?

### Factory and Strategy
Factory **creates** a payment object. Strategy **uses** a payment behavior. A factory can create the strategy.

### Adapter, Decorator, Proxy, and Facade
| | Same interface as original? | Purpose | Real life |
|---|---|---|---|
| Adapter | No, changes it | Make it fit | Travel plug |
| Decorator | Yes | Add features | Coffee extras |
| Proxy | Yes | Control access | Security guard |
| Facade | New, simpler one | Hide many steps | Movie Mode |

### Adapter and Bridge
Adapter **fixes** a mismatch later. Bridge **prevents** too many classes early.

### Bridge and Strategy
Bridge has two growing sides, such as remotes and TVs. Strategy has one changing behavior.

### Strategy and Template Method
| | Strategy | Template Method |
|---|---|---|
| Uses | Composition (*has a*) | Inheritance (*is a*) |
| Changes | Whole behavior | Some steps |
| Can swap at runtime? | Yes | Not on the same object |

### Observer and Mediator
Observer: "Something happened; here is the news." Mediator: "I will organize who talks to whom."

### Observer and Pub/Sub
Observer: the sender keeps the listeners. Pub/Sub: a broker such as Kafka sits between them.

### Facade and Mediator
Facade is one-way: it calls the parts. Mediator is two-way: the parts call it too.

### Command and Strategy
Command is **what action** to run, perhaps later. Strategy is **how** to do it.

### Command and Memento
Both can do undo. Command does the opposite action. Memento restores old data.

### Composite and Decorator
Composite holds **many** children. Decorator wraps **one** object.

### Chain of Responsibility and Decorator
A chain may stop at any handler. A decorator normally always passes the call on.

### Prototype and Memento
Prototype makes a **new object**. Memento takes the same object **back in time**.

### Singleton and Flyweight
Singleton: one object per class. Flyweight: one shared object per kind.

### Abstract Factory and Visitor: what is hard to add?
| | Easy | Hard |
|---|---|---|
| Abstract Factory | New family (Azure) | New product (Table) |
| Visitor | New operation (discount) | New item type (Laptop) |

## Patterns that work together
| Pair | Example |
|---|---|
| Factory + Strategy | Pick a payment strategy by name |
| Template Method + Factory Method | `ImportJob.run()` calls `createParser()` |
| Command + Memento | Undo with a saved state |
| Composite + Iterator or Visitor | Walk through a folder tree |
| Facade + Singleton | One shared facade |
