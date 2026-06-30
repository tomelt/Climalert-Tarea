package ar.edu.utn.ba.ddsi.climalert_martes_vivo.service.impl;

import ar.edu.utn.ba.ddsi.climalert_martes_vivo.client.WeatherApiClient;
import ar.edu.utn.ba.ddsi.climalert_martes_vivo.domain.Weather;
import ar.edu.utn.ba.ddsi.climalert_martes_vivo.dto.WeatherResponse;
import ar.edu.utn.ba.ddsi.climalert_martes_vivo.repository.WeatherRepository;
import ar.edu.utn.ba.ddsi.climalert_martes_vivo.service.WeatherService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class WeatherServiceImpl implements WeatherService {

	private final WeatherApiClient weatherApiClient;
	private final WeatherRepository repository;

	public WeatherServiceImpl(WeatherApiClient weatherApiClient, WeatherRepository repository) {
		this.weatherApiClient = weatherApiClient;
		this.repository = repository;
	}

	@Override
	public void saveClimaActual() {
		WeatherResponse weatherResponse = weatherApiClient.currentWeather();
		repository.save(convertirWeatherData(weatherResponse));
	}

	@Override
	public Weather convertirWeatherData(WeatherResponse data) {
		return new Weather(
				LocalDateTime.now(),
				data.location().name(),
				data.current().tempC(),
				data.current().humidity(),
				data.current().condition().text()
		);
	}

	@Override
	public Optional<Weather> obtenerUltimoClima() {
		return repository.obtenerUltima();
	}


}
