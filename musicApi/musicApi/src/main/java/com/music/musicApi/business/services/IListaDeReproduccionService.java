package com.music.musicApi.business.services;

import com.music.musicApi.domain.entity.ListaDeReproduccion;
import java.util.List;
import java.util.Optional;

public interface IListaDeReproduccionService {
    List<ListaDeReproduccion> listarTodas();
    ListaDeReproduccion crear(ListaDeReproduccion lista);
    Optional<ListaDeReproduccion> obtenerPorId(Long id);
    boolean eliminarPorId(Long id);
    List<ListaDeReproduccion> buscarPorNombre(String nombre);
}