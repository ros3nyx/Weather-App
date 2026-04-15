package weatherapp;

import java.util.*;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        WeatherService service = new WeatherService();

        System.out.print("Inserisci città separate da virgola (es. Milano, New York, Roma): ");
        String input = scanner.nextLine();

        // 📌 Split input
        String[] citiesArray = input.split(",");
        List<String> cities = new ArrayList<>();

        for (String city : citiesArray) {
            city = city.trim();
            if (!city.isEmpty()) {
                cities.add(city);
            }
        }

        // 📊 Lista risultati
        List<WeatherData> results = new ArrayList<>();

        // 🔄 Chiamate API (una per città)
        for (String city : cities) {
            try {
                WeatherData data = service.getForecast(city);
                results.add(data);
            } catch (Exception e) {
                System.out.println("Errore per " + city + ": " + e.getMessage());
                results.add(null);
            }
        }

        // 📊 OUTPUT TABELLARE
        System.out.println("\n=== PREVISIONI METEO ===\n");

        // intestazione
        System.out.printf("%-12s", "Data");
        for (String city : cities) {
            System.out.printf("%-30s", city);
        }
        System.out.println();

        int days = 5;

        for (int i = 0; i < days; i++) {

            // recupera una data valida
            String date = "";
            for (WeatherData wd : results) {
                if (wd != null && wd.getForecast().size() > i) {
                    date = wd.getForecast().get(i).getDate();
                    break;
                }
            }

            System.out.printf("%-12s", date);

            // stampa per ogni città
            for (WeatherData wd : results) {
                if (wd != null && wd.getForecast().size() > i) {
                    WeatherData.DailyForecast day = wd.getForecast().get(i);

                    String text = String.format(
                            "%.1f/%.1f°C | %.1fmm",
                            day.getMinTemp(),
                            day.getMaxTemp(),
                            day.getPrecipitation()
                    );

                    System.out.printf("%-30s", text);
                } else {
                    System.out.printf("%-30s", "N/A");
                }
            }

            System.out.println();
        }

        // 📌 Info extra per ogni città
        System.out.println("\n=== DETTAGLI ===\n");

        for (int i = 0; i < cities.size(); i++) {
            WeatherData wd = results.get(i);
            String city = cities.get(i);

            if (wd != null) {
                System.out.println(city + ":");
                System.out.println("Umidità: " + wd.getHumidity() + " %");
                System.out.println("Vento: " + wd.getWindSpeed() + " km/h");
            } else {
                System.out.println(city + ": dati non disponibili");
            }

            System.out.println();
        }

        scanner.close();
    }
}