package pl.teai.teai_module_8.history;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import pl.teai.teai_module_8.weather.Weather;
import pl.teai.teai_module_8.weather.WeatherService;

import java.util.List;

@Service
public class WeatherHistoryService {
    private WeatherService weatherService;

    private static final Logger log = LoggerFactory.getLogger(WeatherHistoryService.class);
    private final WeatherHistoryRepository weatherHistoryRepository;

    public WeatherHistoryService(WeatherService weatherService, WeatherHistoryRepository weatherHistoryRepository) {
        this.weatherService = weatherService;
        this.weatherHistoryRepository = weatherHistoryRepository;
    }

    @Scheduled(fixedRate = 30000)
    public void saveDataToHistory() {
        Weather weather = weatherService.getWeatherInfo();
        WeatherHistory weatherHistory = new WeatherHistory();
        weatherHistory.setHour_value(weather.getCurrent().getTime());
        weatherHistory.setTemp_value(String.valueOf(weather.getCurrent().getTemperature2m()));
        weatherHistoryRepository.save(weatherHistory);
        log.info("Data saved with scheduled: {}, {}, {}", weatherHistory.getId(), weatherHistory.getHour_value(), weatherHistory.getTemp_value());
    }

    public List<WeatherHistory> getAllHistory() {
        return weatherHistoryRepository.findAll();
    }
}
