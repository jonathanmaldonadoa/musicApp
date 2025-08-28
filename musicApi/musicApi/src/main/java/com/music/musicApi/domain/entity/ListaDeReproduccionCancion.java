package com.music.musicApi.domain.entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "lista_de_reproduccion_cancion")
public class ListaDeReproduccionCancion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "lista_id")
    private Long listaId;

    @Column(name = "cancion_id")
    private Long cancionId;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Long getListaId() {
		return listaId;
	}

	public void setListaId(Long listaId) {
		this.listaId = listaId;
	}

	public Long getCancionId() {
		return cancionId;
	}

	public void setCancionId(Long cancionId) {
		this.cancionId = cancionId;
	}
    
    
}
