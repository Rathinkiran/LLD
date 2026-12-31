package IteratorPattern;

public class Book implements Comparable<Book>{
    private String title;

    public Book(String title)
    {
        this.title = title;
    }

    public String getTitle()
    {
        return title;
    }

    public String toString()
    {
        return "Book{" + "title='" + title + '\'' + '}';
    }

    public int compareTo(Book o)
    {
        return this.title.compareTo(o.title);
    }
}
