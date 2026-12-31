package MementoPattern_Goodcode;

public class TextEditor {
    private String content;

    public void write(String text)
    {
        this.content = text;
    }

    public String getContent()
    {
        return this.content;
    }

    //save the current state of editor
    public EditorMemento save()
    {
       return new EditorMemento(content);
    }

    //Restore (Memento -> update the state of current content)
    public void restore(EditorMemento memento)
    {
        content = memento.getContent();
    }

}
