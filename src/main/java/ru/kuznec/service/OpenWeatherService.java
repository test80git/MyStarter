package ru.kuznec.service;

import com.github.prominence.openweathermap.api.OpenWeatherMapClient;
import com.github.prominence.openweathermap.api.conf.TimeoutSettings;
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
private final TimeoutSettings timeoutSettings;

    public OpenWeatherService(String defaultCity, OpenWeatherMapClient client, TimeoutSettings timeoutSettings) {
        this.defaultCity = defaultCity;
        this.client = client;
        this.timeoutSettings = timeoutSettings;
    }

    /*
     * Получить текстовое описание погоды для выбранного города.
     * @return строка с описанием текущей погоды
     */
    public String getTemperature() {
        Integer timeout = timeoutSettings.getConnectionTimeout();
        Integer readTimeout = timeoutSettings.getReadTimeout();
        System.out.println("\ntimeout = " + timeout + " readTimeout = " + readTimeout);
      timeoutSettings.setReadTimeout(3000);
      timeoutSettings.setConnectionTimeout(3000);

        CurrentWeatherRequester requester = client.currentWeather();

        SingleResultCurrentWeatherRequestTerminator terminator = requester.single()
                .byCityName(defaultCity)
                .unitSystem(UnitSystem.METRIC) // позволяет получать замеры в Цельсиях
                .retrieve();

        Temperature temperature = terminator.asJava().getTemperature();

        return temperature.toString();
    }

    public String getAtmosphere() {
        CurrentWeatherRequester requester = client.currentWeather();

        SingleResultCurrentWeatherRequestTerminator terminator = requester.single()
                .byCityName(defaultCity)
                .unitSystem(UnitSystem.METRIC) // позволяет получать замеры в Цельсиях
                .retrieve();

        AtmosphericPressure atmosphericPressure = terminator.asJava().getAtmosphericPressure();

        return atmosphericPressure.toString();
    }

}
