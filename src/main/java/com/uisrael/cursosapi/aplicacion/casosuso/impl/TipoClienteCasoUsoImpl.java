package com.uisrael.cursosapi.aplicacion.casosuso.impl;

import java.util.List;

import com.uisrael.cursosapi.aplicacion.casosuso.entradas.ITipoClienteCasoUso;
import com.uisrael.cursosapi.dominio.entidades.TipoCliente;
import com.uisrael.cursosapi.dominio.repositorios.ITipoClienteRepositorio;

public class TipoClienteCasoUsoImpl implements ITipoClienteCasoUso {
	
	private final ITipoClienteRepositorio repositorio;
	

	public TipoClienteCasoUsoImpl(ITipoClienteRepositorio repositorio) {
		
		this.repositorio = repositorio;
	}

	@Override
	public TipoCliente crear(TipoCliente tipoCliente) {
		
		return repositorio.guardar(tipoCliente);
	}

	@Override
	public TipoCliente obtenerPorID(int id) {
		
		return repositorio.buscarPorID(id).orElseThrow(()->new RuntimeException("Tipo Cliente no encontrado"));
	}

	@Override
	public List<TipoCliente> listar() {
		
		return repositorio.listarTodos();
	}

	@Override
	public void eliminar(int id) {
		repositorio.eliminar(id);
		
	}

}
