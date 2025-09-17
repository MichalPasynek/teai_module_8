# Aplikacja pogoda + notatki  Spring Boot i Thymeleaf

Ta aplikacja to prosty projekt webowy napisany w Spring Boot z użyciem Thymeleaf, który pozwala na pobieranie danych pogodowych przez API oraz zapisywanie ich do lokalnej bazy H2 (zapis historyczny pogody odbywa się automatycznie co 30s). Dodałem również dodatkowy moduł do dodawania notatek. Tutaj dostępne są podstawowe operacje CRUD.
Dane pogodowe: http://localhost:8080/weatherData
Notatki: http://localhost:8080/notepadData

## Przykładowy widok:

![Widok aplikacji ](https://raw.githubusercontent.com/MichalPasynek/teai_module_8/refs/heads/master/img/shortView.gif)

## Funkcjonalności

- Pobieranie pogody z zewnętrznego API
- Wyświetlanie zapisanych w bazie danych (zapis do bazy odbywa się co 30s)
- Dodawanie notatek (CRUD)
- Responsywny i estetyczny widok z użyciem Bootstrapa


## Jak uruchomić?

1. Sklonuj repozytorium
2. Uruchom Spring Boot Application (np. z IntelliJ lub komendą `./mvnw spring-boot:run`)
3. Otwórz przeglądarkę i przejdź do `http://localhost:8080/weatherData`
4. Enjoy

## Technologie

- Java 17+
- Spring Boot
- Thymeleaf
- Bootstrap 5

---

Stworzono przez [Michał Pasynek]

