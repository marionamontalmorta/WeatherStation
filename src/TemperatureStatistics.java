public class TemperatureStatistics implements Observer {
    private double min = Double.MAX_VALUE, max = -Double.MAX_VALUE, sum = 0;
    private int count = 0;

    @Override
    public void update(double temperature, double humidity, double pressure) {
        min = Math.min(min, temperature);
        max = Math.max(max, temperature);
        sum += temperature;
        count++;
        System.out.printf("Stats -> Min: %.1f °C, Max: %.1f °C, Avg: %.1f °C, Count: %d%n",
                min, max, sum / count, count);
    }
}