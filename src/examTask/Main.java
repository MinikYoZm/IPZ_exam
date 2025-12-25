package examTask;

public class Main {
    public static void main(String[] args) {
        System.out.println("Тест Proxy");
        WeatherService weatherProvider = new WeatherProxy();

        System.out.println("Запит 1:");
        weatherProvider.getTemperature();

        System.out.println("Запит 2:");
        weatherProvider.getTemperature();

        System.out.println("Тест Observer");
        Weather station;
        station = new Weather();
        Phone phone = new Phone();

        station.addObserver(phone);
        station.setTemperature(-3.0);
    }
}