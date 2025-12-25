package examTask;

class WeatherProxy implements WeatherService {
    private RealWeatherService realService;
    private double cachedTemp;
    private long lastUpdate;
    private static final long CACHE_DURATION = 10000;

    public WeatherProxy() {
        this.realService = new RealWeatherService();
    }

    @Override
    public double getTemperature() {
        long now = System.currentTimeMillis();

        if (now - lastUpdate > CACHE_DURATION) {
            System.out.println("Кеш застарів, оновлюємо");
            cachedTemp = realService.getTemperature();
            lastUpdate = now;
        } else {
            System.out.println("Повертаємо дані з кешу");
        }
        return cachedTemp;
    }
}