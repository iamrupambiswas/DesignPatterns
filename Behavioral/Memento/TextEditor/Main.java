package Behavioral.Memento.TextEditor;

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
