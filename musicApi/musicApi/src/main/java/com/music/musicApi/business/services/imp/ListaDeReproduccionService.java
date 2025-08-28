package com.music.musicApi.business.services.imp;

import com.music.musicApi.business.services.IListaDeReproduccionService;
import com.music.musicApi.domain.entity.ListaDeReproduccion;
import com.music.musicApi.persistence.IListaDeReproduccionRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

import com.music.musicApi.persistence.IListaDeReproduccionCancionRepository;

@Service
public class ListaDeReproduccionService implements IListaDeReproduccionService {
    private final IListaDeReproduccionRepository repository;

    public ListaDeReproduccionService(IListaDeReproduccionRepository repository, IListaDeReproduccionCancionRepository listaCancionRepository) {
        this.repository = repository;
    }

    @Override
    public List<ListaDeReproduccion> listarTodas() {
        return repository.findAll();
    }

    @Override
    public ListaDeReproduccion crear(ListaDeReproduccion lista) {
    	lista.setId(null); 
        return repository.save(lista);
    }

    @Override
    public Optional<ListaDeReproduccion> obtenerPorId(Long id) {
        return repository.findById(id);
    }

    @Override
    public boolean eliminarPorId(Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return true;
        }
        return false;
    }

    @Override
    public List<ListaDeReproduccion> buscarPorNombre(String nombre) {
        return repository.findByNombreContainingIgnoreCase(nombre);
    }

}