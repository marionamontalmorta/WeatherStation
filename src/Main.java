public class Main {
    public static void main(String[] args) throws InterruptedException {
        WeatherStation station = new WeatherStation();
        CurrentConditionsDisplay display = new CurrentConditionsDisplay();
        TemperatureAlert alert = new TemperatureAlert();

        station.registerObserver(display);
        station.registerObserver(alert);

        System.out.println("--- First measurement ---");
        station.setMeasurements(24.5, 65, 1013.2);

        System.out.println("--- Second measurement ---");
        station.setMeasurements(32.4, 52, 1008.7);

        station.removeObserver(display);

        System.out.println("--- Third measurement ---");
        station.setMeasurements(35.2, 48, 1005.3);

        station.registerObserver(display);
        station.registerObserver(new TemperatureStatistics());
        WeatherDataGenerator generator = new WeatherDataGenerator();

        while (true) {
            double[] v = generator.getValues();
            System.out.println("--- New measurement ---");
            station.setMeasurements(v[0], v[1], v[2]);
            Thread.sleep(1000);
        }
    }
}