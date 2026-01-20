import java.util.*;

class Solution {
    Stack<Character> doc = new Stack<>();
    Stack<Character> redo = new Stack<>();

    public void append(char x) {
        doc.push(x);
        redo.clear();
    }

    public void undo() {
        if (!doc.isEmpty()) {
            redo.push(doc.pop());
        }
    }

    public void redo() {
        if (!redo.isEmpty()) {
            doc.push(redo.pop());
        }
    }

    public String read() {
        StringBuilder sb = new StringBuilder();
        for (char c : doc) sb.append(c);
        return sb.toString();
    }
}
