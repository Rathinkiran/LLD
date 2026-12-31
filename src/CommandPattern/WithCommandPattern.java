package CommandPattern;

interface Command
{
    void execute();
}

class BoldCommandII implements Command{
    private TextEditorII editor;

    public BoldCommandII(TextEditorII editor)
    {
        this.editor = editor;
    }


    @Override
    public void execute() {
        editor.boldText();
    }
}

class ChangeColor implements Command{
    private TextEditorII editor;

    public ChangeColor(TextEditorII editor)
    {
        this.editor = editor;
    }


    @Override
    public void execute() {
        editor.changecolor();
    }
}

class Button {
    private Command command;

    public void setCommand(Command command)
    {
        this.command = command;
    }

    public void click()
    {
        command.execute();
    }
}

class TextEditorII
{
    public void boldText()
    {
        System.out.println("Text has been bolded");
    }

    public void changecolor()
    {
        System.out.println("Text color has been changed");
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

public class WithCommandPattern {
    public static void main(String[] args) {
        TextEditorII editor = new TextEditorII();
//        Command command = new Command(new BoldCommandII(editor));
        Button button = new Button();

        //Button
        //Decoupled -> one button can be many types of actions ,decoupled from the text editor

        button.setCommand(new BoldCommandII(editor));
        button.click();

        button.setCommand(new ChangeColor(editor));
        button.click();
    }
}
