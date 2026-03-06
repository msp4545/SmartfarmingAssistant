public class WeatherService {
    public static void getWeather(String city) {
        System.out.println("\nWeather data for " + city + ":");
        // Simulated data
        double temperature = 28.0;  // Celsius
        boolean rainExpected = false;
        int humidity = 60; // percentage

        System.out.println("Temperature: " + temperature + "°C");
        System.out.println("Rain expected: " + (rainExpected ? "Yes" : "No"));
        System.out.println("Humidity: " + humidity + "%");

        if(rainExpected) {
            System.out.println("Advice: Avoid irrigation today.");
        } else if(temperature > 35) {
            System.out.println("Advice: High temperature! Irrigate crops frequently.");
        } else {
            System.out.println("Advice: Weather is suitable for farming activities.");
        }
    }
}