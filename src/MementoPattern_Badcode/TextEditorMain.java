package MementoPattern_Badcode;

public class TextEditorMain {
    public static void main(String[] args) {
         TextEditor editor = new TextEditor();
         editor.write("Hello Rathin");
         editor.write("hello Everyone");

        System.out.println(editor.getContent());
    }
}
