
package com.music.musicApi.domain.dto;

import java.util.List;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "DTO para Lista de Reproducción")
public class ListaDeReproduccionCancionDto {
	@Schema(description = "ID de la lista de reproducción", example = "1")
	private Long id;
	@Schema(description = "Nombre de la lista de reproducción", example = "Favoritas")
	private String nombre;
	@Schema(description = "Descripción de la lista de reproducción", example = "Mis canciones favoritas")
	private String descripcion;
	List<CancionDto> canciones;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public List<CancionDto> getCanciones() {
		return canciones;
	}

	public void setCanciones(List<CancionDto> canciones) {
		this.canciones = canciones;
	}

}