package ar.edu.utn.ba.ddsi.climalert_martes_vivo.service;

import ar.edu.utn.ba.ddsi.climalert_martes_vivo.domain.Weather;
import ar.edu.utn.ba.ddsi.climalert_martes_vivo.dto.WeatherResponse;

import java.util.Optional;

public interface WeatherService {

	void saveClimaActual();

	Weather convertirWeatherData(WeatherResponse data);

	Optional<Weather> obtenerUltimoClima();
}
