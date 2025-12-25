package examTask;

class RealWeatherService implements WeatherService {
    @Override
    public double getTemperature() {
        System.out.println("виконується запит");
        return 0;
    }
}
