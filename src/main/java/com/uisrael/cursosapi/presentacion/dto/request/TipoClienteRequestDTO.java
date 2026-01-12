package com.uisrael.cursosapi.presentacion.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class TipoClienteRequestDTO {
	@NotBlank
	private final int id;
	@NotBlank
	private final String nombre;
	@NotBlank
	private final String description;
	@NotBlank
	private final boolean estado; 
}
