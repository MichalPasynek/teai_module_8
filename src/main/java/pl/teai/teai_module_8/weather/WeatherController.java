package pl.teai.teai_module_8.weather;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import pl.teai.teai_module_8.history.WeatherHistory;
import pl.teai.teai_module_8.history.WeatherHistoryService;

import java.util.List;

@Controller
public class WeatherController {
    private WeatherService weatherService;
    private WeatherHistoryService weatherHistoryService;

    public WeatherController(WeatherService weatherService, WeatherHistoryService weatherHistoryService) {
        this.weatherService = weatherService;
        this.weatherHistoryService = weatherHistoryService;
    }

    @GetMapping("/weatherData")
    public String getWeatherData(Model model) {
        Weather weatherInfo = weatherService.getWeatherInfo();
        List<WeatherHistory> historyList = weatherHistoryService.getAllHistory();

        model.addAttribute("weatherInfo", weatherInfo);
        model.addAttribute("historyList", historyList);

        return "weatherData";
    }
}
