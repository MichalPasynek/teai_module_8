package pl.teai.teai_module_8.history;

import org.springframework.data.jpa.repository.JpaRepository;

public interface WeatherHistoryRepository extends JpaRepository<WeatherHistory, Long> {
}
