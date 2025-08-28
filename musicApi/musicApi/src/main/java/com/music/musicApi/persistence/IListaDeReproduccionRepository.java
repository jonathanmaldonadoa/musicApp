package com.music.musicApi.persistence;

import com.music.musicApi.domain.entity.ListaDeReproduccion;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface IListaDeReproduccionRepository extends JpaRepository<ListaDeReproduccion, Long> {
    List<ListaDeReproduccion> findByNombreContainingIgnoreCase(String nombre);
}