package ObserverPattern;

class DisplayDevice
{
    public void showTemp(float temp)
    {
        System.out.println("Current temp : " + temp + "C");
    }
}

class WeatherStation {
    private float temperature;

    private DisplayDevice displayDevice; //can be multiple devices later

    public WeatherStation(DisplayDevice displayDevice)
    {
        this.displayDevice = displayDevice;
    }

    public void setTemperature(float temp)
    {
        this.temperature = temp;
        notifyDevice();
    }

    public void notifyDevice()
    {
        displayDevice.showTemp(temperature);
    }

}
public class WithoutObserverPattern {
    public static void main(String[] args) {
        DisplayDevice displayDevice = new DisplayDevice();
        WeatherStation station = new WeatherStation(displayDevice);
        //Tight coupling b/w station and device
        station.setTemperature(26);
        station.setTemperature(30);



    }
}
