# Memento

> **In one line:** save an object's state so you can go back to it.

## Real-life story
You save a game before a boss fight. If you lose, you load the save.

## The problem
```java
String backup = editor.text; // text must be exposed
editor.text = backup;        // anyone can change it
```
Each caller must know which fields to save.

## The fix
| Role | In your code |
|---|---|
| Object being saved (originator) | `Editor` |
| Snapshot (memento) | `EditorMemento` |
| Keeper (caretaker) | `History` |

Only code in the same package can create or read a memento here. `History` stores it without looking inside.

## Code
```java
// EditorMemento.java
public class EditorMemento {

    private final String text;

    EditorMemento(String text) {
        this.text = text;
    }

    String getText() {
        return text;
    }
}

// Editor.java
public class Editor {

    private String text = "";

    public void type(String words) {
        text += words;
    }

    public String getText() {
        return text;
    }

    public EditorMemento save() {
        return new EditorMemento(text);
    }

    public void restore(EditorMemento memento) {
        text = memento.getText();
    }
}

// History.java
public class History {

    private final Deque<EditorMemento> snapshots = new ArrayDeque<>();

    public void backup(Editor editor) {
        snapshots.push(editor.save());
    }

    public void undo(Editor editor) {
        if (snapshots.isEmpty()) {
            System.out.println("Nothing to undo");
            return;
        }
        editor.restore(snapshots.pop());
    }
}

// Main.java
public class Main {
    public static void main(String[] args) {
        Editor editor = new Editor();
        History history = new History();

        editor.type("Hello");
        history.backup(editor);

        editor.type(" World");
        history.backup(editor);

        editor.type(" oops!");
        System.out.println("Now:    " + editor.getText());

        history.undo(editor);
        System.out.println("Undo 1: " + editor.getText());

        history.undo(editor);
        System.out.println("Undo 2: " + editor.getText());
    }
}
```
Run it from the repo root:
```bash
javac -sourcepath . -d /tmp/dp Behavioral/Memento/TextEditor/*.java && java -cp /tmp/dp Behavioral.Memento.TextEditor.Main
```
Output:
```text
Now:    Hello World oops!
Undo 1: Hello World
Undo 2: Hello
```

## In Java and Spring
- Java: saving a serialized copy of an object uses a similar idea.
- Databases: a transaction savepoint lets you go back to a point. In Spring, `TransactionStatus.createSavepoint()` uses this idea.

## When to use it
- **Use it** for undo, drafts, or save points.
- **Avoid it** when the state is huge and saved often.

## Remember
- A snapshot should not change.
- If the state contains a list, save a **copy** of the list.
- Limit history, or it uses more and more memory.

## Interview questions
**What are the three roles?** Originator, memento, and caretaker.

**Why not just use getters and setters?** They expose inside data. Memento helps keep it private.

**Memento or Command?** Memento saves **data**. Command saves an **action**.

**Memento or Prototype?** Memento goes back to an old state. Prototype makes a new object.
