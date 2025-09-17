package pl.teai.teai_module_8.weather;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class WeatherController {
    private WeatherService weatherService;

    public WeatherController(WeatherService weatherService) {
        this.weatherService = weatherService;
    }

    @GetMapping("/weather")
    public String getWeatherData(Model model) {
        Weather weatherInfo = weatherService.getWeatherInfo();

        model.addAttribute("weatherInfo", weatherInfo);

        return "weatherData";
    }
}
