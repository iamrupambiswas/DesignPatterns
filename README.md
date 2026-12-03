# Design Patterns in Java

A **design pattern** is a known answer to a common code-design problem. This repo has all **23 classic patterns** (called "GoF" after the four authors, the "Gang of Four"), plus Simple Factory. Each has a short note and Java you can run.

## Start here
1. Read the study order below.
2. For each pattern: read the story, run the code, then answer the questions without looking.
3. Revise with the three guides:
   - [Comparisons](docs/Comparisons.md): similar patterns side by side
   - [Interview questions](docs/InterviewQuestions.md): general questions and design practice
   - [Remember and tips](docs/RememberAndTips.md): quick revision sheet

**Short on time?** Learn these eight first: Singleton, Factory, Builder, Strategy, Observer, Decorator, Adapter, Proxy.

## The three groups
| Group | Question it answers |
|---|---|
| Creational | How do I **create** objects? |
| Structural | How do I **connect** objects? |
| Behavioral | How do objects **work together**? |

## Study order
★★★ must know · ★★ good to know · ★ know the idea. These ratings are general advice; companies differ.

### Step 1: Must know
| # | Pattern | Think of | Importance |
|---|---|---|---|
| 1 | [Singleton](Creational/SingleTon/SingleTon.md) | One president | ★★★ |
| 2 | [Factory: Simple and Method](Creational/Factory/Factory.md) | Restaurant kitchen | ★★★ |
| 3 | [Builder](Creational/Builder/Builder.md) | Custom sandwich | ★★★ |
| 4 | [Strategy](Behavioral/Strategy/Strategy.md) | Ways to pay | ★★★ |
| 5 | [Observer](Behavioral/Observer/Observer.md) | YouTube subscribers | ★★★ |
| 6 | [Decorator](Structural/Decorator/Decorator.md) | Coffee extras | ★★★ |
| 7 | [Adapter](Structural/Adapter/Adapter.md) | Travel plug | ★★★ |
| 8 | [Proxy](Structural/Proxy/Proxy.md) | Security guard | ★★★ |

### Step 2: Often useful
| # | Pattern | Think of | Importance |
|---|---|---|---|
| 9 | [Facade](Structural/Facade/Facade.md) | Movie Mode button | ★★ |
| 10 | [Abstract Factory](Creational/AbstractFactory/AbstractFactory.md) | Matching furniture | ★★ |
| 11 | [State](Behavioral/State/State.md) | Online order | ★★ |
| 12 | [Command](Behavioral/Command/Command.md) | Remote with undo | ★★ |
| 13 | [Template Method](Behavioral/TemplateMethod/TemplateMethod.md) | Tea recipe | ★★ |
| 14 | [Chain of Responsibility](Behavioral/ChainOfResponsibility/ChainOfResponsibility.md) | Expense approval | ★★ |
| 15 | [Composite](Structural/Composite/Composite.md) | Files and folders | ★★ |

### Step 3: Complete the set
| # | Pattern | Think of | Importance |
|---|---|---|---|
| 16 | [Iterator](Behavioral/Iterator/Iterator.md) | Next song | ★ |
| 17 | [Prototype](Creational/Prototype/Prototype.md) | Photocopy | ★ |
| 18 | [Bridge](Structural/Bridge/Bridge.md) | Any remote, any TV | ★ |
| 19 | [Flyweight](Structural/FlyWeight/FlyWeight.md) | Shared tree types | ★ |
| 20 | [Mediator](Behavioral/Mediator/Mediator.md) | Control tower | ★ |
| 21 | [Memento](Behavioral/Memento/Memento.md) | Game save | ★ |
| 22 | [Visitor](Behavioral/Visitor/Visitor.md) | Tax officer | ★ |
| 23 | [Interpreter](Behavioral/Interpreter/Interpreter.md) | Reading music | ★ |

## Run an example
Use Java 17 or newer, from this folder. Every note has its exact command and output. For example:
```bash
javac -sourcepath . -d /tmp/dp Behavioral/Command/SmartHome/*.java && java -cp /tmp/dp Behavioral.Command.SmartHome.Main
```
`/tmp/dp` is a throwaway folder for compiled files. On Windows, choose another folder.

In the notes, package and import lines are left out of code blocks, as are comments in `Main`. The Java files have the full code.

## Before you start
Know these words:
- **Interface:** a list of methods a class promises to have.
- **Inheritance:** a class *is a* kind of another class.
- **Composition:** a class *has* another object inside it.
- **Coupling:** how much one class depends on another. Less is usually better.
- **Open/Closed Principle:** add new code without changing old code.
