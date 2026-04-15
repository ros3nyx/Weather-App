package weatherapp;

import java.net.URI;
import java.net.http.*;
import java.util.*;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import com.google.gson.*;

public class WeatherService {

    private final HttpClient client = HttpClient.newHttpClient();

    public WeatherData getForecast(String city) throws Exception {
        double[] coords = getCoordinates(city);

        String url = "https://api.open-meteo.com/v1/forecast?latitude=" + coords[0]
                + "&longitude=" + coords[1]
                + "&daily=temperature_2m_max,temperature_2m_min,precipitation_sum"
                + "&hourly=relativehumidity_2m"
                + "&current_weather=true"
                + "&timezone=auto";

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        JsonObject json = JsonParser.parseString(response.body()).getAsJsonObject();

        //  vento
        double wind = json
                .getAsJsonObject("current_weather")
                .get("windspeed")
                .getAsDouble();

        //  umidità (primo valore disponibile)
        JsonArray humidityArray = json
                .getAsJsonObject("hourly")
                .getAsJsonArray("relativehumidity_2m");

        double humidity = humidityArray.get(0).getAsDouble();

        //  dati giornalieri
        JsonObject daily = json.getAsJsonObject("daily");

        JsonArray dates = daily.getAsJsonArray("time");
        JsonArray maxTemps = daily.getAsJsonArray("temperature_2m_max");
        JsonArray minTemps = daily.getAsJsonArray("temperature_2m_min");
        JsonArray rain = daily.getAsJsonArray("precipitation_sum");

        List<WeatherData.DailyForecast> forecastList = new ArrayList<>();

        for (int i = 0; i < Math.min(5, dates.size()); i++) {
            String date = dates.get(i).getAsString();
            double max = maxTemps.get(i).getAsDouble();
            double min = minTemps.get(i).getAsDouble();
            double precipitation = rain.get(i).getAsDouble();

            forecastList.add(new WeatherData.DailyForecast(date, max, min, precipitation));
        }

        return new WeatherData(forecastList, wind, humidity);
    }

    private double[] getCoordinates(String city) throws Exception {
        String encodedCity = URLEncoder.encode(city, StandardCharsets.UTF_8);

        String url = "https://geocoding-api.open-meteo.com/v1/search?name="
                + encodedCity + "&count=1";

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        JsonObject json = JsonParser.parseString(response.body()).getAsJsonObject();
        JsonArray results = json.getAsJsonArray("results");

        if (results == null || results.size() == 0) {
            throw new Exception("Città non trovata");
        }

        JsonObject first = results.get(0).getAsJsonObject();

        double lat = first.get("latitude").getAsDouble();
        double lon = first.get("longitude").getAsDouble();

        return new double[]{lat, lon};
    }
}