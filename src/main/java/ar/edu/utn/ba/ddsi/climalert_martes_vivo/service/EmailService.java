package ar.edu.utn.ba.ddsi.climalert_martes_vivo.service;

import ar.edu.utn.ba.ddsi.climalert_martes_vivo.domain.Weather;

public interface EmailService {

	void enviarAlerta(Weather clima);

}
