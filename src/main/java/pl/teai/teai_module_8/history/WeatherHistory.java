package pl.teai.teai_module_8.history;

import jakarta.persistence.*;

@Entity
@Table(name = "weather_history")
public class WeatherHistory {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String hour_value;
    private String temp_value;

    public WeatherHistory() {
    }

    public String getTemp_value() {
        return temp_value;
    }

    public void setTemp_value(String temp_value) {
        this.temp_value = temp_value;
    }

    public String getHour_value() {
        return hour_value;
    }

    public void setHour_value(String hour_value) {
        this.hour_value = hour_value;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
}
