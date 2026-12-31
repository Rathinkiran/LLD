package MementoPattern_Goodcode;


public class TextEditorMain {
    public static void main(String[] args) {
        TextEditor editor = new TextEditor();
        Caretaker caretaker = new Caretaker();

        editor.write("Hello Rathin");
        caretaker.saveState(editor);

        editor.write("hello Everyone");
        caretaker.saveState(editor);

        caretaker.undo(editor);

        System.out.println(editor.getContent());
    }
}
