package Behavioral.Memento.TextEditor;

public class EditorMemento {

    private final String text;

    EditorMemento(String text) {
        this.text = text;
    }

    String getText() {
        return text;
    }
}
