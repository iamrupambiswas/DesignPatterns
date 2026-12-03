# Composite

> **In one line:** treat one item and a group of items in the same way.

## Real-life story
A folder contains files and other folders. You can open the details of either one.

## The problem
```java
for (Object item : items) {
    if (item instanceof File) { /* show file */ }
    else if (item instanceof Folder) { /* loop inside again */ }
}
```
Every caller must know the difference.

## The fix
| Role | In your code |
|---|---|
| Shared interface | `FileSystemComponent` |
| Single item (leaf) | `File` |
| Group (composite) | `Folder` |

A `Folder` holds `FileSystemComponent` objects, so it can hold files **or folders**.

## Code
```java
// FileSystemComponent.java
public interface FileSystemComponent {
    void showDetails();
}

// File.java
public class File implements FileSystemComponent {

    private String name;

    public File(String name) {
        this.name=name;
    }

    @Override
    public void showDetails() {
        System.out.println("File : " + name);
    }
    
}

// Folder.java
public class Folder implements FileSystemComponent {

    private String name;
    private List<FileSystemComponent> children = new ArrayList<>();

    public Folder(String name) {
        this.name=name;
    }

    public void add(FileSystemComponent child) {
        children.add(child);
    }

    public void remove(FileSystemComponent child) {
        children.remove(child);
    }

    @Override
    public void showDetails() {
        System.out.println("Folder : " + name);

        for(FileSystemComponent child: children) {
            child.showDetails();
        }
    }
    
}

// Main.java
public class Main {

    public static void main(String[] args) {

        File file1 = new File("Resume.pdf");
        File file2 = new File("Photo.jpg");
        File file3 = new File("Notes.txt");

        Folder documents = new Folder("Documents");
        documents.add(file1);
        documents.add(file3);

        Folder pictures = new Folder("Pictures");
        pictures.add(file2);

        Folder root = new Folder("Root");

        root.add(documents);
        root.add(pictures);

        root.showDetails();
    }
}
```
Run it from the repo root:
```bash
javac -d /tmp/dp Structural/Composite/FileSystem/*.java && java -cp /tmp/dp Main
```
Output:
```text
Folder : Root
Folder : Documents
File : Resume.pdf
File : Notes.txt
Folder : Pictures
File : Photo.jpg
```

## In Java and Spring
- Java: a Swing `Container` holds components and is itself a component.
- Spring: `CompositeCacheManager` holds cache managers and acts as one.

## When to use it
- **Use it** for trees: folders, menus, company teams, or product categories.
- **Avoid it** for a flat list. Use `List`.

## Remember
- If you draw a **tree**, think Composite.
- The group calls the same method on its children. This is recursion.
- Do not add a folder to itself or its own child. Your example does not check this and would recurse until a stack overflow.

## Interview questions
**Why is `add()` only in `Folder`?** A file cannot have children. This is type-safe. Putting `add()` in the interface treats everything alike, but then `File.add()` has no useful meaning.

**Composite or Decorator?** Composite has many children and forms a tree. Decorator wraps one object and adds behavior.

**How would you find total size?** Add `getSize()`. A file returns its size; a folder adds its children's sizes.

**Which patterns work well with it?** Iterator to walk the tree and Visitor to add operations.
