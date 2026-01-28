package ru.kuznec.config;

import com.github.prominence.openweathermap.api.OpenWeatherMapClient;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import ru.kuznec.service.OpenWeatherService;

@Configuration
@EnableConfigurationProperties(OpenWeatherMapProperties.class)
public class OpenWeatherMapAutoConfiguration {
    @Bean
    @ConditionalOnMissingBean
    public OpenWeatherService weatherService(OpenWeatherMapProperties properties) {
        // Создаем клиент с настройками таймаутов
        OpenWeatherMapClient client = new OpenWeatherMapClient(properties.getSdkKey());
        client.setConnectionTimeout(properties.getConnectionTimeout());
        client.setReadTimeout(properties.getReadTimeout());

        return new OpenWeatherService(properties.getCity(), client);
    }

}
