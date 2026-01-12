package com.uisrael.cursosapi.aplicacion.casosuso.impl;

import java.util.List;

import com.uisrael.cursosapi.aplicacion.casosuso.entradas.IClienteCasoUso;
import com.uisrael.cursosapi.dominio.entidades.Cliente;
import com.uisrael.cursosapi.dominio.repositorios.IClienteRepositorio;

public class ClienteCasoUsoImpl implements IClienteCasoUso {

	private final IClienteRepositorio repositorio;
	
	public ClienteCasoUsoImpl(IClienteRepositorio repositorio) {
		
		this.repositorio = repositorio;
	}

	@Override
	public Cliente crear(Cliente cliente) {
		return repositorio.guardar(cliente);
	}

	@Override
	public Cliente obtenerPorID(int id) {
		
		return repositorio.buscarPorID(id).orElseThrow(()->new RuntimeException("Cliente no encontrado"));
	}

	@Override
	public List<Cliente> listar() {
		
		return repositorio.listarTodos();
	}

	@Override
	public void eliminar(int id) {
		repositorio.eliminar(id);
		
	}

}
