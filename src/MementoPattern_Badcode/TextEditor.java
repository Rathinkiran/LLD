package MementoPattern_Badcode;
/*
A text editor where the use can undo changes, such as test addition, deletion or formatting .
 The editor stores snapshots of its state (text content) after each change , enabling the user to
 revert to previous states
* */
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
}
