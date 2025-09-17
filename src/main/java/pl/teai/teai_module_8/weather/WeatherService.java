package pl.teai.teai_module_8.weather;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class WeatherService {
    private String API = "https://api.open-meteo.com/v1/forecast?latitude=54.0996&longitude=20.7707&current=temperature_2m&forecast_days=1";

    public Weather getWeatherInfo() {
        RestTemplate restTemplate = new RestTemplate();
        Weather forObject = restTemplate.getForObject(API, Weather.class);
        return forObject;
    }
}
