package com.uisrael.cursosapi.dominio.entidades;

public final class TipoCliente {

		private final int id;
		private final String nombre;
		private final String description;
		private final boolean estado; // True: activo - false:eliminado
		
		
		public TipoCliente(int id, String nombre, String description, boolean estado) {
			
			this.id = id;
			this.nombre = nombre;
			this.description = description;
			this.estado = estado;
		}


		public int getId() {
			return id;
		}


		public String getNombre() {
			return nombre;
		}


		public String getDescription() {
			return description;
		}


		public boolean isEstado() {
			return estado;
		}

		 @Override
		 public String toString() {
			return "TipoCliente [id=" + id + ", nombre=" + nombre + ", description=" + description + ", estado=" + estado+"]";
		 }
		 
		

}
