package com.music.musicApi.business.facade.imp;

import com.music.musicApi.business.facade.IListaDeReproduccionFacade;
import com.music.musicApi.business.mapper.CancionMapper;
import com.music.musicApi.business.mapper.ListaDeReproduccionMapper;
import com.music.musicApi.business.services.ICancionService;
import com.music.musicApi.business.services.IListaDeReproduccionService;
import com.music.musicApi.domain.dto.CancionDto;
import com.music.musicApi.domain.dto.ListaDeReproduccionCancionDto;
import com.music.musicApi.domain.dto.ListaDeReproduccionDto;
import com.music.musicApi.domain.entity.Cancion;
import com.music.musicApi.domain.entity.ListaDeReproduccion;
import com.music.musicApi.domain.entity.ListaDeReproduccionCancion;
import com.music.musicApi.persistence.CancionesEjemplo;
import com.music.musicApi.persistence.IListaDeReproduccionCancionRepository;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ListaDeReproduccionFacade implements IListaDeReproduccionFacade {
	private final IListaDeReproduccionService service;
	private final IListaDeReproduccionCancionRepository listaCancionRepository;
	private final ICancionService cancionService;

	public ListaDeReproduccionFacade(IListaDeReproduccionService service,
			IListaDeReproduccionCancionRepository listaCancionRepository, ICancionService cancionService) {
		this.service = service;
		this.listaCancionRepository = listaCancionRepository;
		this.cancionService = cancionService;
	}

	@Override
	public List<ListaDeReproduccionDto> listarTodas() {
		return ListaDeReproduccionMapper.toDtoList(service.listarTodas());
	}

	@Override
	public ListaDeReproduccionDto crear(ListaDeReproduccionDto lista) {
		ListaDeReproduccion entity = ListaDeReproduccionMapper.toEntity(lista);
		ListaDeReproduccion created = service.crear(entity);
		
		// Agregar canciones de ejemplo a la nueva lista creada
		List<Cancion> ejemplo = CancionesEjemplo.obtenerCancionesEjemplo();
		for (Cancion cancion : ejemplo) {
			cancionService.crear(cancion);
		}
		
		// Asociar canciones a la lista de reproducción
		for (Cancion cancion : ejemplo) {
			ListaDeReproduccionCancion relacion = new ListaDeReproduccionCancion();
			relacion.setListaId(created.getId());
			relacion.setCancionId(cancion.getId());
			listaCancionRepository.save(relacion);
		}
		
		

		return ListaDeReproduccionMapper.toDto(created);
	}

	@Override
	public Optional<ListaDeReproduccionDto> obtenerPorId(Long id) {
		Optional<ListaDeReproduccion> entityOpt = service.obtenerPorId(id);
		return entityOpt.map(ListaDeReproduccionMapper::toDto);
	}

	@Override
	public boolean eliminarPorId(Long id) {
		return service.eliminarPorId(id);
	}

	@Override
	public List<ListaDeReproduccionDto> buscarPorNombre(String nombre) {
		return ListaDeReproduccionMapper.toDtoList(service.buscarPorNombre(nombre));
	}

	@Override
	public ListaDeReproduccionCancionDto obtenerCancionesPorNombreLista(String nombreLista) {
		List<ListaDeReproduccion> listas = service.buscarPorNombre(nombreLista);
		if (listas.isEmpty()) {
			throw new RuntimeException("No se encontró ninguna lista con el nombre: " + nombreLista);
		}

		ListaDeReproduccion lista = listas.get(0); // Suponiendo que tomamos la primera coincidencia
		Long listaId = lista.getId();

		List<ListaDeReproduccionCancion> cancionescaniones = listaCancionRepository.findCancionesByListaId(listaId);
		if (cancionescaniones.isEmpty()) {
			throw new RuntimeException("No se encontraron canciones para la lista con ID: " + listaId);
		}

		List<CancionDto> canciones = new ArrayList<>();

		for (ListaDeReproduccionCancion relacion : cancionescaniones) {
			Long cancionId = relacion.getCancionId();
			Optional<Cancion> entityOpt = cancionService.obtenerPorId(cancionId);

			entityOpt.map(CancionMapper::toDto).ifPresent(canciones::add);
		}
		ListaDeReproduccionCancionDto resultado = new ListaDeReproduccionCancionDto();
		resultado.setId(listaId);
		resultado.setNombre(lista.getNombre());
		resultado.setCanciones(canciones);

		return resultado;

	}
}