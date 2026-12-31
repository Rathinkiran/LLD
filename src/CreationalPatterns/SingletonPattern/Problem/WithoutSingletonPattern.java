package CreationalPatterns.SingletonPattern.Problem;

public class WithoutSingletonPattern
{
    public static void main(String[] args) {
        AppSettings appSettings = new AppSettings();
        AppSettings appSettings1 = new AppSettings();

        System.out.println(appSettings.getApiKey());
        System.out.println(appSettings1.getApiKey());
        System.out.println(appSettings1 == appSettings);
    }


}
