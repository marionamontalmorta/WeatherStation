## Participants of the Observer pattern

- **Subject (interface):** `Subject`. It declares the methods to manage observers: `registerObserver()`, `removeObserver()` and `notifyObservers()`.
- **Concrete Subject:** `WeatherStation`. It stores the list of observers and the current measurements (temperature, humidity and pressure). When `setMeasurements()` is called, it saves the new values and calls `notifyObservers()`.
- **Observer (interface):** `Observer`. It declares the method `update(temperature, humidity, pressure)` that every observer must implement.
- **Concrete Observers:** `CurrentConditionsDisplay`, `TemperatureAlert` and `TemperatureStatistics`. Each one implements `update()` and decides what to do with the data: show the current conditions, show a warning if the temperature is above 30 °C, or calculate statistics.
- **Client:** `Main`. It creates the station and the observers, subscribes and unsubscribes them and sends the measurements (manually and with `WeatherDataGenerator`).

## Loose coupling and adding new observers

`WeatherStation` only knows the `Observer` interface, not the concrete classes. It keeps a `List<Observer>` and only calls `update()` on each one, so it does not know what each observer does with the data. Each observer is responsible for its own behaviour.

Because of this, adding a new type of observer does not require changing `WeatherStation`. We only need to create a new class that implements `Observer` and register it with `registerObserver()`. For example, `TemperatureStatistics` was added without modifying the station. Observers can also subscribe and unsubscribe at any time while the program is running.

The original classes `CurrentConditionsDisplay` and `TemperatureAlert` keep their original methods (`display()` and `checkTemperature()`). Their `update()` method just calls them, so the original functionality is preserved.