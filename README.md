# Weather Forecast Application

A simple web-based weather application built with **Java Spring Boot**.  
It fetches real-time weather data from the **OpenWeatherMap API** and displays:

- Current temperature (°C)
- Current humidity (%)
- A simple 5-day forecast (one entry per day)

## Features

- Search weather by city name
- Displays current weather details
- Shows a 5-day forecast in a clean table
- Built with Spring Boot + Thymeleaf
- Styled using Bootstrap 5

## Tech Stack

- **Backend:** Java 17, Spring Boot 3
- **View Layer:** Thymeleaf templates
- **Styling:** Bootstrap 5 (CDN)
- **HTTP Client:** RestTemplate
- **Data Format:** JSON (OpenWeatherMap API)

## Project Structure

- `WeatherAppApplication.java` – Main Spring Boot application class
- `WeatherController.java` – Handles `/` and `/weather` routes
- `WeatherService.java` – Calls the OpenWeatherMap API
- `ForecastEntry.java` – Simple model to hold forecast data
- `templates/index.html` – Search form page
- `templates/weather.html` – Weather results + forecast page

## How to Run

1. Install **Java 17** and **Maven**.
2. Clone or download the project.
3. Configure your API key in `src/main/resources/application.properties`:

   ```properties
   weather.api.key=YOUR_API_KEY_HERE
