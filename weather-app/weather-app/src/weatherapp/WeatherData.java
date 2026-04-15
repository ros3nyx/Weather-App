package weatherapp;

import java.util.List;

public class WeatherData {

    public static class DailyForecast {
        private String date;
        private double maxTemp;
        private double minTemp;
        private double precipitation;

        public DailyForecast(String date, double maxTemp, double minTemp, double precipitation) {
            this.date = date;
            this.maxTemp = maxTemp;
            this.minTemp = minTemp;
            this.precipitation = precipitation;
        }

        public String getDate() { return date; }
        public double getMaxTemp() { return maxTemp; }
        public double getMinTemp() { return minTemp; }
        public double getPrecipitation() { return precipitation; }
    }

    private List<DailyForecast> forecast;
    private double windSpeed;
    private double humidity;

    public WeatherData(List<DailyForecast> forecast, double windSpeed, double humidity) {
        this.forecast = forecast;
        this.windSpeed = windSpeed;
        this.humidity = humidity;
    }

    public List<DailyForecast> getForecast() { return forecast; }
    public double getWindSpeed() { return windSpeed; }
    public double getHumidity() { return humidity; }
}