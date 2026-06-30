package ar.edu.utn.ba.ddsi.climalert_martes_vivo.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "weatherapi")
@Data
public class RestWeatherProperties {

	private String baseUrl;
	private String key;
	private String location;

}
