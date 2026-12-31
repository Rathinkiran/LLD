package TemplateMethodPattern;


abstract class DataParser {
    public final void parse()
    {
        openFile();
        parseData();
        closeFile();
    }

    protected void openFile()
    {
        System.out.println("Opening a File");
    }

    protected void closeFile()
    {
        System.out.println("Closing a File");
    }

    protected abstract void parseData();
}

//CSV Parser

class CSVParserII extends DataParser{

    @Override
    protected void parseData() {
        System.out.println("Parsing CSV Data");

    }
}

class JSONParserII extends DataParser{

    @Override
    protected void parseData() {
        System.out.println("Parsing JSON Data");
    }
}
public class WithTemplateMethod {
    public static void main(String[] args) {
        DataParser csvParser = new CSVParserII();
        DataParser jsonParser = new JSONParserII();

        csvParser.parse();

        jsonParser.parse();
    }
}
