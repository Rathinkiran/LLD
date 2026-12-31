package CreationalPatterns.PrototypePattern.Problem;

public class GamePiece
{
    public String getColor() {
        return color;
    }

    public int getPosition() {
        return position;
    }

    private String color;

    public void setColor(String color) {
        this.color = color;
    }

    public void setPosition(int position) {
        this.position = position;
    }

    private int position;

    public GamePiece(String color , int position)
    {
        this.color = color;
        this.position = position;
    }

    public String toString()
    {
        return "GamePiece{" +
                "color='" + color + '\'' +
                ", position=" + position +
                '}';
    }
}
