package ar.edu.utn.ba.ddsi.climalert_martes_vivo;

import ar.edu.utn.ba.ddsi.climalert_martes_vivo.config.RestWeatherProperties;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
@EnableConfigurationProperties(RestWeatherProperties.class)
public class ClimalertMartesVivoApplication {

	public static void main(String[] args) {
		SpringApplication.run(ClimalertMartesVivoApplication.class, args);
	}

}
