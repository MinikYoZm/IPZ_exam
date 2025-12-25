package examTask;
import java.util.ArrayList;
import java.util.List;

class Weather {
    private List<Observer> observers = new ArrayList<>();
    private double temperature;

    public void addObserver(Observer o) {
        observers.add(o);
    }

    public void setTemperature(double temp) {
        this.temperature = temp;
        notifyObservers();
    }

    private void notifyObservers() {
        for (Observer o : observers) {
            o.update(temperature);
        }
    }
}