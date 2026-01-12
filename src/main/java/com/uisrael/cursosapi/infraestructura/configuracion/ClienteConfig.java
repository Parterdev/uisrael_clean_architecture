package com.uisrael.cursosapi.infraestructura.configuracion;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.uisrael.cursosapi.aplicacion.casosuso.entradas.IClienteCasoUso;
import com.uisrael.cursosapi.aplicacion.casosuso.entradas.ITipoClienteCasoUso;
import com.uisrael.cursosapi.aplicacion.casosuso.impl.ClienteCasoUsoImpl;
import com.uisrael.cursosapi.aplicacion.casosuso.impl.TipoClienteCasoUsoImpl;
import com.uisrael.cursosapi.dominio.repositorios.IClienteRepositorio;
import com.uisrael.cursosapi.dominio.repositorios.ITipoClienteRepositorio;
import com.uisrael.cursosapi.infraestructura.persistencia.adaptadores.ClienteRepositorioImpl;
import com.uisrael.cursosapi.infraestructura.persistencia.adaptadores.TipoClienteRepositorioImpl;
import com.uisrael.cursosapi.infraestructura.persistencia.mapeadores.IClienteJpaMapper;
import com.uisrael.cursosapi.infraestructura.persistencia.mapeadores.ITipoClienteJpaMapper;
import com.uisrael.cursosapi.infraestructura.repositorios.IClienteJpaRepositorio;
import com.uisrael.cursosapi.infraestructura.repositorios.ITipoClienteJpaRepositorio;

@Configuration
public class ClienteConfig {
	
	@Bean
	IClienteRepositorio clienteRepositorio(IClienteJpaRepositorio jpaRepository, IClienteJpaMapper mapper) {
		return new ClienteRepositorioImpl(jpaRepository, mapper);
	}
	
	@Bean
	IClienteCasoUso clienteCasoUso(IClienteRepositorio repositorio) {
		return new ClienteCasoUsoImpl(repositorio);
	}
	@Bean
	ITipoClienteRepositorio tipoClienteRepositorio(ITipoClienteJpaRepositorio jpaRepository, ITipoClienteJpaMapper mapper) {
		return new TipoClienteRepositorioImpl(jpaRepository, mapper);
	}
	
	@Bean
	ITipoClienteCasoUso tipoClienteCasoUso(ITipoClienteRepositorio repositorio) {
		return new TipoClienteCasoUsoImpl(repositorio);
	}
}

