package com.uisrael.cursosapi.aplicacion.casosuso.entradas;

import java.util.List;


import com.uisrael.cursosapi.dominio.entidades.TipoCliente;

public interface ITipoClienteCasoUso {
	TipoCliente crear(TipoCliente tipoCliente);
	TipoCliente obtenerPorID(int id);
	List<TipoCliente> listar();
	void eliminar(int id);
}
