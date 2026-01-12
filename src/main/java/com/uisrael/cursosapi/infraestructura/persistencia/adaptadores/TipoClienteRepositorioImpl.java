package com.uisrael.cursosapi.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;



import com.uisrael.cursosapi.dominio.entidades.TipoCliente;
import com.uisrael.cursosapi.dominio.repositorios.ITipoClienteRepositorio;
import com.uisrael.cursosapi.infraestructura.persistencia.jpa.TipoClienteJpa;
import com.uisrael.cursosapi.infraestructura.persistencia.mapeadores.ITipoClienteJpaMapper;
import com.uisrael.cursosapi.infraestructura.repositorios.ITipoClienteJpaRepositorio;

public class TipoClienteRepositorioImpl implements ITipoClienteRepositorio {
	
	private final ITipoClienteJpaRepositorio jpaRepositorio;
	private final ITipoClienteJpaMapper entityMapper;
	
	public TipoClienteRepositorioImpl(ITipoClienteJpaRepositorio jpaRepositorio, ITipoClienteJpaMapper entityMapper) {
		
		this.jpaRepositorio = jpaRepositorio;
		this.entityMapper = entityMapper;
	}

	@Override
	public TipoCliente guardar(TipoCliente tipoCliente) {
		TipoClienteJpa entity= entityMapper.toEntity(tipoCliente);
		TipoClienteJpa guardado= jpaRepositorio.save(entity);
		return entityMapper.toDomain(guardado);
	}

	@Override
	public Optional<TipoCliente> buscarPorID(int id) {
		
		return jpaRepositorio.findById(id).map(entityMapper::toDomain);
	}

	@Override
	public List<TipoCliente> listarTodos() {
		return jpaRepositorio.findAll().stream().map(entityMapper::toDomain).toList();
		}

	@Override
	public void eliminar(int id) {
		jpaRepositorio.deleteById(id);
	}
	

}
