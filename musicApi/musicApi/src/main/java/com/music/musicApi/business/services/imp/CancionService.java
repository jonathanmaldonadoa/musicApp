package com.music.musicApi.business.services.imp;

import org.springframework.stereotype.Service;

import com.music.musicApi.business.services.ICancionService;
import com.music.musicApi.domain.entity.Cancion;
import com.music.musicApi.persistence.ICancionRepository;
import com.music.musicApi.persistence.CancionesEjemplo;

import java.util.List;
import java.util.Optional;

@Service
public class CancionService implements ICancionService {

    private final ICancionRepository repository;

    public CancionService(ICancionRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<Cancion> listarTodas() {
        return repository.findAll();
    }

    @Override
    public Cancion crear(Cancion cancion) {
        cancion.setId(null);
        Cancion nueva = repository.save(cancion);
        return nueva;
    }

    @Override
    public Optional<Cancion> obtenerPorId(Long id) {
        return repository.findById(id);
    }

    @Override
    public void eliminarPorId(Long id) {
        repository.deleteById(id);
    }
}