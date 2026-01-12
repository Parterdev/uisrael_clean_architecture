package com.uisrael.cursosapi.presentacion.controladores;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.uisrael.cursosapi.aplicacion.casosuso.entradas.ITipoClienteCasoUso;
import com.uisrael.cursosapi.presentacion.dto.request.TipoClienteRequestDTO;
import com.uisrael.cursosapi.presentacion.dto.response.TipoClienteResponseDTO;
import com.uisrael.cursosapi.presentacion.mapeadores.ITipoClienteDtoMapper;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/tipoCliente")
public class TipoClienteControlador {
	private final ITipoClienteCasoUso tipoClienteCasoUso;
	private final ITipoClienteDtoMapper mapper;
	

	public TipoClienteControlador(ITipoClienteCasoUso tipoClienteCasoUso, ITipoClienteDtoMapper mapper) {
	
		this.tipoClienteCasoUso = tipoClienteCasoUso;
		this.mapper = mapper;
	}

	@GetMapping
	public List<TipoClienteResponseDTO> listar() {
		return tipoClienteCasoUso.listar().stream().map(mapper::toResponseDTO).toList();
	}
	
	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public TipoClienteResponseDTO crear(@Valid @RequestBody TipoClienteRequestDTO request) {
		return mapper.toResponseDTO(tipoClienteCasoUso.crear(mapper.toDomain(request)));
	}
}
