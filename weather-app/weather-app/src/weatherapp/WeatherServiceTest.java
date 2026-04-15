package weatherapp;

public class WeatherServiceTest {

    public static void main(String[] args) {
        testGetForecastNotNull();
        testForecastContainsDays();
    }

    // Test 1
    public static void testGetForecastNotNull() {
        WeatherService service = new WeatherService();

        try {
            WeatherData data = service.getForecast("Milano");

            if (data != null) {
                System.out.println("testGetForecastNotNull PASSATO");
            } else {
                System.out.println("testGetForecastNotNull FALLITO");
            }

        } catch (Exception e) {
            System.out.println("testGetForecastNotNull ERRORE: " + e.getMessage());
        }
    }

    // Test 2
    public static void testForecastContainsDays() {
        WeatherService service = new WeatherService();

        try {
            WeatherData data = service.getForecast("Roma");

            if (data.getForecast().size() >= 3) {
                System.out.println("testForecastContainsDays PASSATO");
            } else {
                System.out.println("testForecastContainsDays FALLITO");
            }

        } catch (Exception e) {
            System.out.println("testForecastContainsDays ERRORE: " + e.getMessage());
        }
    }
}