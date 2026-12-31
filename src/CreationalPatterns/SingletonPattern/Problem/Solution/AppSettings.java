package CreationalPatterns.SingletonPattern.Problem.Solution;

public class AppSettings
{
    //step 1 : Private static instance of the class
    private static AppSettings instance;

    private String databaseUrl;

    private String apiKey;

    //step 2 : Private constructor to prevent direct object creationcon
    private AppSettings()
    {
        databaseUrl = "12345678";
        apiKey = "87654321";
    }

    //step 3 : Public static method to get the single instance
    public static AppSettings getInstance()
    {
        if(instance == null)
         instance = new AppSettings();

        return instance;
    }

    public String getDatabaseUrl() {
        return databaseUrl;
    }

    public String getApiKey()
    {
        return apiKey;
    }
}
