package ar.edu.utn.ba.ddsi.climalert_martes_vivo.client;

import ar.edu.utn.ba.ddsi.climalert_martes_vivo.config.RestWeatherProperties;
import ar.edu.utn.ba.ddsi.climalert_martes_vivo.dto.WeatherResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;

@Component
public class WeatherApiClient {

	private final RestTemplate restTemplate;
	private final RestWeatherProperties properties;

	public WeatherApiClient(RestTemplate restTemplate, RestWeatherProperties properties) {
		this.restTemplate = restTemplate;
		this.properties = properties;
	}

	public WeatherResponse currentWeather() {
		URI uri = UriComponentsBuilder.fromUriString(properties.getBaseUrl())
				.path("/current.json")
				.queryParam("key", properties.getKey())
				.queryParam("q", properties.getLocation())
				.build()
				.toUri();
		return restTemplate.getForObject(uri, WeatherResponse.class);
	}
}
