package Behavioral.Memento.TextEditor;

import java.util.ArrayDeque;
import java.util.Deque;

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
