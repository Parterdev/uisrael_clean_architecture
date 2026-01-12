package com.uisrael.cursosapi.aplicacion.casosuso.entradas;

import java.util.List;


import com.uisrael.cursosapi.dominio.entidades.Cliente;

public interface IClienteCasoUso {
	Cliente crear(Cliente cliente);
	Cliente obtenerPorID(int id);
	List<Cliente> listar();
	void eliminar(int id);

}
