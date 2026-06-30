package ar.edu.utn.ba.ddsi.climalert_martes_vivo.repository;

import ar.edu.utn.ba.ddsi.climalert_martes_vivo.domain.Weather;

import java.util.Optional;

public interface WeatherRepository {

	void save(Weather weather);

	Optional<Weather> obtenerUltima();
}
