# Factory

> **In one line:** ask a factory for an object instead of writing `new` everywhere.

## Real-life story
In a restaurant you say "one pizza." The kitchen decides how to make it. You never enter the kitchen.

## The problem
```java
if (type.equals("PDF")) {
    new PdfParser().parse(data);
} else if (type.equals("CSV")) {
    new CsvParser().parse(data);
}
```
If five classes contain this code, adding Excel means changing five classes.

## Two kinds you must know
| | Simple Factory | Factory Method |
|---|---|---|
| How it picks | `if` or `switch` | A subclass decides |
| To add Excel | Edit the factory | Add a new subclass |
| One of the 23 classic patterns? | No | Yes |
| Your example | `DocumentParserFactory` | `ImportJob` |

## Code 1: Simple Factory
```java
// DocumentParser.java
public interface DocumentParser {
    void parse(byte[] data);
}

// PdfParser.java
public class PdfParser implements DocumentParser {
    @Override
    public void parse(byte[] data) {
        System.out.println("Extracted text content from PDF file!");
    }
}

// CsvParser.java
public class CsvParser implements DocumentParser {
    @Override
    public void parse(byte[] data) {
        System.out.println("Extracted text content from CSV file!");
    }
}

// DocumentParserFactory.java
public class DocumentParserFactory {
    public DocumentParser createParser(String type) {
        if(type.equals("PDF")) {
            return new PdfParser();
        }
        if(type.equals("CSV")) {
            return new CsvParser();
        }
        throw new IllegalArgumentException("Invalid type!");
    }
}

// Main.java
public class Main {
    public static void main(String[] args) {

        DocumentParserFactory documentParserFactory = new DocumentParserFactory();
        DocumentParser pdfParser = documentParserFactory.createParser("PDF");
        pdfParser.parse(null);
        DocumentParser csvParser = documentParserFactory.createParser("CSV");
        csvParser.parse(null);
    }
}
```
Run it from the repo root:
```bash
javac -sourcepath . -d /tmp/dp Creational/Factory/*.java && java -cp /tmp/dp Creational.Factory.Main
```
Output:
```text
Extracted text content from PDF file!
Extracted text content from CSV file!
```

`NotificationSystem` (Email, SMS) and `PaymentSystem` (UPI, Credit Card) work the same way.

## Code 2: Factory Method
The parent class knows the steps. Each child chooses the parser.

```java
// ImportJob.java
public abstract class ImportJob {

    // The factory method: subclasses decide which parser to create
    protected abstract DocumentParser createParser();

    public void run(byte[] data) {
        System.out.println("Import started");
        createParser().parse(data);
        System.out.println("Import finished");
    }
}

// PdfImportJob.java
public class PdfImportJob extends ImportJob {
    @Override
    protected DocumentParser createParser() {
        return new PdfParser();
    }
}

// CsvImportJob.java
public class CsvImportJob extends ImportJob {
    @Override
    protected DocumentParser createParser() {
        return new CsvParser();
    }
}

// Main.java
public class Main {
    public static void main(String[] args) {
        ImportJob pdfJob = new PdfImportJob();
        pdfJob.run(new byte[0]);

        ImportJob csvJob = new CsvImportJob();
        csvJob.run(new byte[0]);
    }
}
```
Run it from the repo root:
```bash
javac -sourcepath . -d /tmp/dp Creational/Factory/FactoryMethodSystem/*.java && java -cp /tmp/dp Creational.Factory.FactoryMethodSystem.Main
```
Output:
```text
Import started
Extracted text content from PDF file!
Import finished
Import started
Extracted text content from CSV file!
Import finished
```

## In Java and Spring
- Java: `Calendar.getInstance()` picks a class for you. `Collection.iterator()` is a Factory Method.
- Spring: `BeanFactory` creates and hands out beans.
- Spring can collect every parser into a map, so there is no `if` chain:
```java
@Service
class ParserRegistry {
    private final Map<String, DocumentParser> parsers; // key = bean name

    ParserRegistry(Map<String, DocumentParser> parsers) {
        this.parsers = parsers;
    }

    DocumentParser get(String name) {
        DocumentParser parser = parsers.get(name);
        if (parser == null) {
            throw new IllegalArgumentException("Unknown parser: " + name);
        }
        return parser;
    }
}
```

## When to use it
- **Use it** when the exact class is chosen at runtime, or when creating the object takes many steps.
- **Avoid it** when there is one class and a plain `new` is clear.

## Remember
- The caller should know the **interface**, not the real class.
- A factory **creates**. It should not also do the work.
- Say "Simple Factory" or "Factory Method" in interviews. Plain "Factory" is vague.

## Interview questions
**Does Simple Factory follow the Open/Closed Principle?** Not fully. The callers stay unchanged, but the factory must be edited for each new type.

**Simple Factory or Factory Method?** Simple Factory picks with a condition. Factory Method lets a subclass pick.

**Factory Method or Abstract Factory?** Factory Method makes one product. Abstract Factory makes a matching set.

**Is a static factory method, such as `List.of()`, the Factory Method pattern?** No. Subclasses do not override it.

**Factory or Strategy?** Factory decides which object to **create**. Strategy decides which behavior to **use**.
