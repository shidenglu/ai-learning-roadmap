class Memento {
    private final String text;

    Memento(String text) { this.text = text; }

    String getText() { return text; }
}

class Editor {
    private String text = "";

    void write(String value) { text += value; }
    String getText() { return text; }

    Memento save() { return new Memento(text); }

    void restore(Memento memento) {
        text = memento.getText();
    }
}

public class MementoDemo {
    public static void main(String[] args) {
        Editor editor = new Editor();
        editor.write("Hello");
        Memento snapshot = editor.save();

        editor.write(" World");
        System.out.println(editor.getText());

        editor.restore(snapshot);
        System.out.println(editor.getText());
    }
}