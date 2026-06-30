package ar.edu.utn.ba.ddsi.climalert_martes_vivo.service.impl;

import ar.edu.utn.ba.ddsi.climalert_martes_vivo.domain.Weather;
import ar.edu.utn.ba.ddsi.climalert_martes_vivo.service.EmailService;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import java.time.format.DateTimeFormatter;

@Service
public class EmailServiceImpl implements EmailService {

	private static final String[] DESTINATARIOS = {
			"admin@clima.com",
			"emergencias@clima.com",
			"meteorologia@clima.com"
	};

	private final JavaMailSender mailSender;

	public EmailServiceImpl(JavaMailSender mailSender) {
		this.mailSender = mailSender;
	}

	@Override
	public void enviarAlerta(Weather clima) {
		SimpleMailMessage mensaje = new SimpleMailMessage();
		mensaje.setTo(DESTINATARIOS);
		mensaje.setSubject("Alerta climatica - Climalert");
		mensaje.setText(armarCuerpo(clima));
		mailSender.send(mensaje);
	}

	private String armarCuerpo(Weather clima) {
		return """
             Se detecto una condicion climatica critica.

             Fecha: %s
             Ubicacion: %s
             Temperatura: %.1f C
             Humedad: %d %%
             Condicion: %s
             """.formatted(
				clima.getFecha().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss")),
				clima.getUbicacion(),
				clima.getTemperatura(),
				clima.getHumedad(),
				clima.getCondicion()
		);
	}
}
