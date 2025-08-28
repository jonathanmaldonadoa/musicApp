package com.music.musicApi.business.services;



import java.util.List;
import java.util.Optional;

import com.music.musicApi.domain.entity.Cancion;

public interface ICancionService {

    List<Cancion> listarTodas();

    Cancion crear(Cancion cancion);

    Optional<Cancion> obtenerPorId(Long id);

    void eliminarPorId(Long id);
}
