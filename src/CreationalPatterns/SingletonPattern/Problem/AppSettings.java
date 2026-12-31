package CreationalPatterns.SingletonPattern.Problem;

public class AppSettings
{
    private String databaseUrl;

    private String apiKey;

    AppSettings()
    {
        databaseUrl = "12345678";
        apiKey = "87654321";
    }

    public String getDatabaseUrl() {
        return databaseUrl;
    }

    public String getApiKey()
    {
        return apiKey;
    }
}

