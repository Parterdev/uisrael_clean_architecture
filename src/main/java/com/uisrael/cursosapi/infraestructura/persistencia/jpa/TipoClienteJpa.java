package com.uisrael.cursosapi.infraestructura.persistencia.jpa;

import java.io.Serializable;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name="tipo_cliente")
public class TipoClienteJpa implements Serializable {

	
	private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private  int idTipoCliente;
	private  String nombre;
	private  String description;
	private  boolean estado;
	
	@OneToMany(mappedBy = "fkTipoCliente")
	private List<ClienteJpa> clientes;
	
	
}
