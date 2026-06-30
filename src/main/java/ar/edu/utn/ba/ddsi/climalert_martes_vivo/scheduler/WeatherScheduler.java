package ar.edu.utn.ba.ddsi.climalert_martes_vivo.scheduler;

import ar.edu.utn.ba.ddsi.climalert_martes_vivo.service.WeatherService;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class WeatherScheduler {

	private final WeatherService weatherService;

	public WeatherScheduler(WeatherService weatherService) {
		this.weatherService = weatherService;
	}

	@Scheduled(fixedRate = 5 * 60 * 1000)
	public void obtenerYGuardarClima() {
		weatherService.saveClimaActual();
	}
}
