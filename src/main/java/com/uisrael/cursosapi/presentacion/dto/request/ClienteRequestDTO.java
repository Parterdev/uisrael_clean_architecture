package com.uisrael.cursosapi.presentacion.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ClienteRequestDTO {
	@NotBlank
	 private  String nombre;
	@NotBlank
	 private  String apellido;
	@NotBlank 
	 private  String ci;
	@NotBlank 
	 private  String telefono;
	@NotBlank 
	private  String direccion;
	@NotBlank
	private  boolean estado;
}
