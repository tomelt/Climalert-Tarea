package ar.edu.utn.ba.ddsi.climalert_martes_vivo.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public record Actual(@JsonProperty("temp_c") double tempC, int humidity, Condicion condition) {
}
