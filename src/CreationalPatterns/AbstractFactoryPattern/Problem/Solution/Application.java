package CreationalPatterns.AbstractFactoryPattern.Problem.Solution;

interface Button {
    void render();
}

interface ScrollBar
{
    void scroll();
}

//Windows UI components
class WindowsButton implements Button{
    public void render()
    {
        System.out.println("Rendering Windows button");
    }
}

class WindowsScrollBar implements ScrollBar{
    public void scroll()
    {
        System.out.println("Scrolling Windows Scroll Bar");
    }
}

//MacOs components
class MacOsButton implements Button{
    public void render()
    {
        System.out.println("Rendering MacOs button");
    }
}

class MacOsScrollBar implements ScrollBar{
    public void scroll()
    {
        System.out.println("Scrolling MacOs Scroll Bar");
    }
}

//Abstract Factory interface
interface UIFactory{
    Button createButton();

    ScrollBar createScrollBar();
}

//Concrete Implementation
class WindowsFactory implements UIFactory {

    @Override
    public Button createButton() {
        return new WindowsButton();
    }

    @Override
    public ScrollBar createScrollBar() {
        return new WindowsScrollBar();
    }
}

class MacOSFactory implements UIFactory{

    @Override
    public Button createButton() {
        return new MacOsButton();
    }

    @Override
    public ScrollBar createScrollBar() {
        return new MacOsScrollBar();
    }
}

public class Application
{
    private Button button;
    private ScrollBar scrollBar;

    public Application(UIFactory factory)
    {
        this.button  = factory.createButton();
        this.scrollBar = factory.createScrollBar();
    }

    public void renderUI()
    {
        button.render();
        scrollBar.scroll();
    }

    public static void main(String[] args)
    {
       UIFactory Factory = new MacOSFactory();
       Application app = new Application(Factory);
       app.renderUI();

    }
}
