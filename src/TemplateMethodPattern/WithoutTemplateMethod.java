package TemplateMethodPattern;

//CSV parser
class CSVParser {
    public void parse()
    {
        openFile();

        System.out.println("parsing a CSV file");

        closeFile();
    }

    public void openFile()
    {
        System.out.println("Opening File");
    }


    public void closeFile()
    {
        System.out.println("Closing File");
    }
}

class JSONParser {
    public void parse()
    {
        openFile();

        System.out.println("parsing a JSON file");

        closeFile();
    }

    public void openFile()
    {
        System.out.println("Opening File");
    }


    public void closeFile()
    {
        System.out.println("Closing File");
    }
}

public class WithoutTemplateMethod {
    public static void main(String[] args) {
        CSVParser csvparser = new CSVParser();
        JSONParser jsonParser = new JSONParser();

        csvparser.parse();
        jsonParser.parse();
    }
}
