# Abstract Factory

> **In one line:** a factory that makes a whole set of matching objects.

## Real-life story
You buy a "Victorian" furniture set. The chair and sofa match. The shop never mixes in a modern sofa.

## The problem
```java
Chair chair = new VictorianChair();
Sofa sofa = new ModernSofa(); // oops, they do not match
```
Nothing stops the mix-up.

## The fix
| Role | In your code |
|---|---|
| Products | `Chair`, `Sofa` |
| Abstract factory | `FurnitureFactory` |
| Real factories | `ModernFurnitureFactory`, `VictorianFurnitureFactory` |
| Client | `Application` |

Choose the factory once. Everything it makes then matches.

## Code
```java
// Chair.java
public interface Chair {
    void sitOn();
}

// Sofa.java
public interface Sofa {
    void loungeOn();
}

// FurnitureFactory.java
public interface FurnitureFactory {
    Chair createChair();
    Sofa  createSofa();
}

// VictorianChair.java
public class VictorianChair implements Chair{
    @Override
    public void sitOn() {
        System.out.println("Sitting on an ornate velvet chair!");
    }
}

// VictorianSofa.java
public class VictorianSofa implements Sofa{
    @Override
    public void loungeOn() {
        System.out.println("Lounging on a grand Victorian sofa!");
    }
}

// VictorianFurnitureFactory.java
public class VictorianFurnitureFactory implements FurnitureFactory {
    
    @Override
    public Chair createChair() {
        return new VictorianChair();
    }

    @Override
    public Sofa createSofa() {
        return new VictorianSofa();
    }
}

// Main.java
class Application {
    private Chair chair;
    private Sofa sofa;

    public Application(FurnitureFactory factory) {
        this.chair = factory.createChair();
        this.sofa = factory.createSofa();
    }

    public void testFurniture() {
        chair.sitOn();
        sofa.loungeOn();
    }
}

public class Main {
    public static void main(String[] args) {

        FurnitureFactory heritageBrand = new VictorianFurnitureFactory();
        Application app2 = new Application(heritageBrand);
        app2.testFurniture();
    }
}
```
Run it from the repo root:
```bash
javac -sourcepath . -d /tmp/dp Creational/AbstractFactory/Furniture/*.java && java -cp /tmp/dp Creational.AbstractFactory.Furniture.Main
```
Output:
```text
Sitting on an ornate velvet chair!
Lounging on a grand Victorian sofa!
```

The modern classes have the same shape.

## Second example: cloud providers
In `MultiCloudInfrastructureManager`, AWS makes EC2 + S3 + RDS. GCP makes Compute Engine + Cloud Storage + Cloud SQL.

```java
// CloudFactory.java
public interface CloudFactory {
    ComputerInstance getComputerInstance();
    BlobStorage storeBlobStorage();
    DatabaseInstance getDbInstance();
}

// AwsCloudFactory.java
public class AwsCloudFactory implements CloudFactory{

    @Override
    public ComputerInstance getComputerInstance() {
        return new Ec2();
    }

    @Override
    public BlobStorage storeBlobStorage() {
        return new S3();
    }

    @Override
    public DatabaseInstance getDbInstance() {
        return new Rds();
    }
    
}
```
Run it from the repo root:
```bash
javac -sourcepath . -d /tmp/dp Creational/AbstractFactory/MultiCloudInfrastructureManager/*.java && java -cp /tmp/dp Creational.AbstractFactory.MultiCloudInfrastructureManager.Main
```
Output:
```text
You got an AWS EC2 instance!
Storing the object in AWS S3 object storage!
Storing your data in AWS RDS!
You got an GCP computer instance!
Storing the object in GCP Cloud Storage!
Storing your data in GCP cloud sql!
```

## In Java and Spring
- Java: one JDBC `Connection` makes matching `Statement` and `PreparedStatement` objects for its database.
- Spring: use a profile to choose the factory.
```java
@Configuration
class CloudConfig {
    @Bean @Profile("aws")
    CloudFactory aws() { return new AwsCloudFactory(); }

    @Bean @Profile("gcp")
    CloudFactory gcp() { return new GcpCloudFactory(); }
}
```

## When to use it
- **Use it** when objects must come from the same family.
- **Avoid it** when you make one kind of object. Use Factory.

## Remember
- New **family** (Azure): easy. Add new classes.
- New **product** (Table): hard. Every factory must change.
- Keyword: **matching family**.

## Interview questions
**How is it different from Factory Method?** It makes several matching products through one factory object. Factory Method makes one product and relies on a subclass.

**What is its biggest weakness?** Adding a new product means editing every factory.

**Where would you use it?** Cloud providers, light and dark themes, or database vendors.

**Does it use Factory Method inside?** Often. Each `create...()` method can be one.
