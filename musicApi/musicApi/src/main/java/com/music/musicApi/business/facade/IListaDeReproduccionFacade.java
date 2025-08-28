package com.music.musicApi.business.facade;

import com.music.musicApi.domain.dto.ListaDeReproduccionCancionDto;
import com.music.musicApi.domain.dto.ListaDeReproduccionDto;
import java.util.List;
import java.util.Optional;

public interface IListaDeReproduccionFacade {
    List<ListaDeReproduccionDto> listarTodas();
    ListaDeReproduccionDto crear(ListaDeReproduccionDto lista);
    Optional<ListaDeReproduccionDto> obtenerPorId(Long id);
    boolean eliminarPorId(Long id);
    List<ListaDeReproduccionDto> buscarPorNombre(String nombre);
    ListaDeReproduccionCancionDto obtenerCancionesPorNombreLista(String nombreLista);
}