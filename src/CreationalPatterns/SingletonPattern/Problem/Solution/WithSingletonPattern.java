package CreationalPatterns.SingletonPattern.Problem.Solution;

import CreationalPatterns.SingletonPattern.Problem.Solution.AppSettings;

public class WithSingletonPattern
{
    public static void main(String[] args) {
        AppSettings appSettings =  AppSettings.getInstance();
        AppSettings appSettingsCopy = AppSettings.getInstance();

        System.out.println(appSettings.getApiKey());
        System.out.println(appSettingsCopy.getApiKey());
        System.out.println(appSettings == appSettingsCopy);
    }


}
