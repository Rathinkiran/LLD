package ObserverPattern;

import java.net.SocketTimeoutException;
import java.util.ArrayList;
import java.util.List;

//Observer Pattern
interface Observer {
    void update(float temp);
}

interface Subject {
    void attach(Observer obs);
    void detach(Observer obs);

    void notifyObservers();
}


class WeatherStationIn implements Subject {
    private float temperature;
    private List<Observer> observerList;

    WeatherStationIn()
    {
        observerList = new ArrayList<>();
    }

    public void setTemperature(float temperature)
    {
        this.temperature = temperature;
        notifyObservers();
    }

    @Override
    public void attach(Observer obs)
    {
        observerList.add(obs);

    }

    @Override
    public void detach(Observer obs)
    {
        observerList.remove(obs);
    }

    @Override
    public void notifyObservers()
    {
        for(Observer obs : observerList)
        {
            obs.update(temperature); // shld implement as Run time polymorphism as diff device will have diff method to update temperature
        }

    }
}

class DisplayDeviceIn implements Observer
{
    String deviceName;
    public DisplayDeviceIn(String deviceName)
    {
        this.deviceName = deviceName;
    }

    @Override
    public void update(float temp)
    {
        //here there shld be actual functionality
        System.out.println("Temp on " + deviceName +  " is "+temp);
    }
}

class MobileDevice implements Observer
{
    String mobileDeviceName;
    public MobileDevice(String mobileDeviceName)
    {
        this.mobileDeviceName = mobileDeviceName;
    }

    @Override
    public void update(float temp)
    {
        System.out.println("Temp on " + mobileDeviceName +  " is "+temp);
    }
}

public class ObserverPattern
{
    public static void main(String[] args)
    {
        //create a publisher
        WeatherStationIn station = new WeatherStationIn();

        //create subscribers
        DisplayDeviceIn device = new DisplayDeviceIn("Samsung LCD");
        MobileDevice mobileDevice = new MobileDevice("SAMSUNG s25 ULTRA");

        station.attach(device);
        station.attach(mobileDevice);
        station.detach(device);

        station.setTemperature(24);
        station.setTemperature(33);

    }
}
