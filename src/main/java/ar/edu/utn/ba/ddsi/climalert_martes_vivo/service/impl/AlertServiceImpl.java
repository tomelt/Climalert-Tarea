package ar.edu.utn.ba.ddsi.climalert_martes_vivo.service.impl;

import ar.edu.utn.ba.ddsi.climalert_martes_vivo.domain.Weather;
import ar.edu.utn.ba.ddsi.climalert_martes_vivo.service.AlertService;
import ar.edu.utn.ba.ddsi.climalert_martes_vivo.service.EmailService;
import ar.edu.utn.ba.ddsi.climalert_martes_vivo.service.WeatherService;
import org.springframework.stereotype.Service;

@Service
public class AlertServiceImpl implements AlertService {

	private final WeatherService weatherService;
	private final EmailService emailService;

	public AlertServiceImpl(WeatherService weatherService, EmailService emailService) {
		this.weatherService = weatherService;
		this.emailService = emailService;
	}

	@Override
	public void alertarSegunTemperatura() {
		this.weatherService.obtenerUltimoClima().ifPresent(clima -> {
			if(esCondicionCritica(clima)){
				emailService.enviarAlerta(clima);
			}
		});
	}

	private boolean esCondicionCritica(Weather clima) {
		return clima.getTemperatura() > 35 && clima.getHumedad() > 60;
	}
}
