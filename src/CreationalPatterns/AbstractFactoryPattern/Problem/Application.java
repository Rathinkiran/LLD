package CreationalPatterns.AbstractFactoryPattern.Problem;
//Windows UI components
class WindowsButton {
    public void render()
    {
        System.out.println("Rendering Windows button");
    }
}

class WindowsScrollBar {
    public void scroll()
    {
        System.out.println("Scrolling Windows Scroll Bar");
    }
}

//MacOs components
class MacOsButton {
    public void render()
    {
        System.out.println("Rendering MacOs button");
    }
}

class MacOsScrollBar {
    public void scroll()
    {
        System.out.println("Scrolling MacOs Scroll Bar");
    }
}



public class Application
{
    public static void main(String[] args) {
        //Windows UI
     WindowsButton button = new WindowsButton();
     WindowsScrollBar scrollBar = new WindowsScrollBar();
     //problem with above code : tightly coupled , Modify client code for MacOs related object,
        // hard to extend

     button.render();
     scrollBar.scroll();
    }
}
