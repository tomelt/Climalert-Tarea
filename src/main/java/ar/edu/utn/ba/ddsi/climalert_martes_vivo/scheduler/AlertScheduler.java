package ar.edu.utn.ba.ddsi.climalert_martes_vivo.scheduler;

import ar.edu.utn.ba.ddsi.climalert_martes_vivo.service.AlertService;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class AlertScheduler {

	private final AlertService alertService;

	public AlertScheduler(AlertService alertService) {
		this.alertService = alertService;
	}

	@Scheduled(fixedRate = 60 * 1000)
	public void verificarAlerta() {
		alertService.alertarSegunTemperatura();
	}
}
