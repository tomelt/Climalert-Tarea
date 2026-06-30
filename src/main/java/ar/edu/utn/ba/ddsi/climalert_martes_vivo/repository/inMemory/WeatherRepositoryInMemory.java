package ar.edu.utn.ba.ddsi.climalert_martes_vivo.repository.inMemory;

import ar.edu.utn.ba.ddsi.climalert_martes_vivo.domain.Weather;
import ar.edu.utn.ba.ddsi.climalert_martes_vivo.repository.WeatherRepository;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class WeatherRepositoryInMemory implements WeatherRepository {

	private final List<Weather> historialDeClima = new ArrayList<>();

	@Override
	public void save(Weather weather) {
		historialDeClima.add(weather);
	}

	@Override
	public Optional<Weather> obtenerUltima() {
		if (historialDeClima.isEmpty()) {
			return Optional.empty();
		}
		return Optional.of(historialDeClima.getLast());
	}
}
