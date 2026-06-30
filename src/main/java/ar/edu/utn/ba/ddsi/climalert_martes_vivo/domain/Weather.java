package ar.edu.utn.ba.ddsi.climalert_martes_vivo.domain;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class Weather {
	private LocalDateTime fecha;
	private String ubicacion;
	private double temperatura;
	private int humedad;
	private String condicion;

	public Weather(LocalDateTime fecha, String ubicacion, double temperatura, int humedad, String condicion) {
		this.fecha = fecha;
		this.ubicacion = ubicacion;
		this.temperatura = temperatura;
		this.humedad = humedad;
		this.condicion = condicion;
	}
}
