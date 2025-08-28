package com.music.musicApi.persistence;

import com.music.musicApi.domain.entity.ListaDeReproduccionCancion;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface IListaDeReproduccionCancionRepository extends JpaRepository<ListaDeReproduccionCancion, Long> {
    List<ListaDeReproduccionCancion> findByListaId(Long listaId);
    List<ListaDeReproduccionCancion> findCancionesByListaId(Long listaId);
}