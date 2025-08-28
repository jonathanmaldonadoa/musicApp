package com.music.musicApi.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import io.swagger.v3.oas.annotations.media.Schema;


@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Dto que representa una canción en el sistema")
public class CancionDto {

    @Schema(description = "Identificador único de la canción", example = "1", accessMode = Schema.AccessMode.READ_ONLY)
    private Long id;

    @Schema(description = "Título de la canción", example = "Imagine")
    private String titulo;

    @Schema(description = "Nombre del artista o banda", example = "John Lennon")
    private String artista;

    @Schema(description = "Nombre del álbum donde aparece la canción", example = "Imagine")
    private String album;

    @Schema(description = "Año de lanzamiento", example = "1971")
    private String anno;

    @Schema(description = "Género musical de la canción", example = "Rock")
    private String genero;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public String getArtista() {
		return artista;
	}

	public void setArtista(String artista) {
		this.artista = artista;
	}

	public String getAlbum() {
		return album;
	}

	public void setAlbum(String album) {
		this.album = album;
	}

	public String getAnno() {
		return anno;
	}

	public void setAnno(String anno) {
		this.anno = anno;
	}

	public String getGenero() {
		return genero;
	}

	public void setGenero(String genero) {
		this.genero = genero;
	}


}
