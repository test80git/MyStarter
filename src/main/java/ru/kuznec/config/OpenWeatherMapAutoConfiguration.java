package ru.kuznec.config;

import com.github.prominence.openweathermap.api.OpenWeatherMapClient;
import com.github.prominence.openweathermap.api.conf.TimeoutSettings;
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
        return new OpenWeatherService(properties.getCity(),
                new OpenWeatherMapClient(properties.getSdkKey()),
                new TimeoutSettings());
    }

}
