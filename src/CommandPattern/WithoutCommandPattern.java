package CommandPattern;

import org.w3c.dom.Text;

class TextEditor
{
    public void boldText()
    {
        System.out.println("Text has been bolded");
    }

    public void italicizeText()
    {
        System.out.println("Text has been italicized");
    }

    public void underlinetext()
    {
        System.out.println("Text has been underlined");
    }
}

class BoldButton {
    private TextEditor editor;

    public BoldButton(TextEditor editor)
    {
        this.editor = editor;
    }

    public void click()
    {
        editor.boldText();
    }

}


class ItalicButton {
    private TextEditor editor;

    public ItalicButton(TextEditor editor)
    {
        this.editor = editor;
    }

    public void click()
    {
        editor.italicizeText();
    }

}
public class WithoutCommandPattern {
    public static void main(String[] args) {
        TextEditor editor = new TextEditor();
        BoldButton boldbutton = new BoldButton(editor);

        boldbutton.click();

        ItalicButton italicbutton = new ItalicButton(editor);

        italicbutton.click();
    }
}
