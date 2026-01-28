package ru.kuznec.service;

import com.github.prominence.openweathermap.api.OpenWeatherMapClient;
import com.github.prominence.openweathermap.api.enums.UnitSystem;
import com.github.prominence.openweathermap.api.model.AtmosphericPressure;
import com.github.prominence.openweathermap.api.model.Temperature;
import com.github.prominence.openweathermap.api.request.weather.CurrentWeatherRequester;
import com.github.prominence.openweathermap.api.request.weather.single.SingleResultCurrentWeatherRequestTerminator;

// Именно этот класс мы будем использовать в клиентском приложении для получения информации по погоде
public class OpenWeatherService {
    /**
     * Название города, для которого мы будем получать информацию по погоде.
     */
    private final String defaultCity;
    /*
     * OpenWeatherMap клиент из библиотеки openweathermap-api.
     */
    private final OpenWeatherMapClient client;

    public OpenWeatherService(String defaultCity, OpenWeatherMapClient client) {
        this.defaultCity = defaultCity;
        this.client = client;

    }


    // Существующий метод использует defaultCity
    public String getTemperature() {
        return getTemperature(defaultCity);
    }

    // Новый метод с параметром города
    public String getTemperature(String city) {
        CurrentWeatherRequester requester = client.currentWeather();

        SingleResultCurrentWeatherRequestTerminator terminator = requester.single()
                .byCityName(city)  // Используем переданный город
                .unitSystem(UnitSystem.METRIC)
                .retrieve();

        Temperature temperature = terminator.asJava().getTemperature();
        return temperature.toString();
    }


    // Аналогично для атмосферного давления
    public String getAtmosphere() {
        return getAtmosphere(defaultCity);
    }

    public String getAtmosphere(String city) {
        CurrentWeatherRequester requester = client.currentWeather();

        SingleResultCurrentWeatherRequestTerminator terminator = requester.single()
                .byCityName(city)  // Используем переданный город
                .unitSystem(UnitSystem.METRIC)
                .retrieve();
        AtmosphericPressure atmosphericPressure = terminator.asJava().getAtmosphericPressure();

        System.out.println("Atmospheric: "+atmosphericPressure.toString());
        Double seaLevelValue = atmosphericPressure.getSeaLevelValue();
        double v = seaLevelValue * 7.50064E-01;
        System.out.println("value: " + v);

        return String.valueOf(v);
    }

}
