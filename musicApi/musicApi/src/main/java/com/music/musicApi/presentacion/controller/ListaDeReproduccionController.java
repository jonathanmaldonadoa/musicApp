package com.music.musicApi.presentacion.controller;

import com.music.musicApi.business.facade.IListaDeReproduccionFacade;
import com.music.musicApi.domain.dto.ListaDeReproduccionCancionDto;
import com.music.musicApi.domain.dto.ListaDeReproduccionDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Tag(name = "Lista de Reproduccion", description = "Operaciones sobre listas de reproducción")
@RestController
@RequestMapping("/lists")
public class ListaDeReproduccionController {
	private final IListaDeReproduccionFacade facade;

	public ListaDeReproduccionController(IListaDeReproduccionFacade facade) {
		this.facade = facade;
	}

	@Operation(summary = "Listar todas las listas de reproducción")
	@PreAuthorize("isAuthenticated()")
	@GetMapping
	public List<ListaDeReproduccionDto> listarTodas() {
		return facade.listarTodas();
	}

	@Operation(summary = "Crear una nueva lista de reproducción")
	@PreAuthorize("isAuthenticated()")
	@PostMapping
	public ResponseEntity<ListaDeReproduccionDto> crear(@RequestBody ListaDeReproduccionDto dto) {
		ListaDeReproduccionDto creada = facade.crear(dto);
		return ResponseEntity.ok(creada);
	}

	@Operation(summary = "Obtener una lista de reproducción por ID")
	@PreAuthorize("isAuthenticated()")
	@GetMapping("/buscarid/{id}")
	public ResponseEntity<ListaDeReproduccionDto> obtenerPorId(@PathVariable Long id) {
		Optional<ListaDeReproduccionDto> dto = facade.obtenerPorId(id);
		return dto.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
	}

	@Operation(summary = "Buscar listas de reproducción por nombre")
	@PreAuthorize("isAuthenticated()")
	@GetMapping("/buscarnombre/{nombre}")
	public ResponseEntity<List<ListaDeReproduccionDto>> buscarPorNombre(@PathVariable String nombre) {
		List<ListaDeReproduccionDto> listas = facade.buscarPorNombre(nombre);
		if (listas.isEmpty()) {
			return ResponseEntity.notFound().build();
		}
		return ResponseEntity.ok(listas);
	}

	@Operation(summary = "Obtener canciones asociadas a una lista de reproducción por nombre")
	@PreAuthorize("isAuthenticated()")
	@GetMapping("/{nombre}")
	public ResponseEntity<ListaDeReproduccionCancionDto> obtenerCancionesPorNombreLista(@PathVariable String nombre) {
		ListaDeReproduccionCancionDto canciones = facade.obtenerCancionesPorNombreLista(nombre);

		if (canciones == null) {
			return ResponseEntity.notFound().build();
		}

		return ResponseEntity.ok(canciones);
	}

	@Operation(summary = "Eliminar una lista de reproducción por ID")
	@PreAuthorize("isAuthenticated()")
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> eliminarPorId(@PathVariable Long id) {
		boolean eliminada = facade.eliminarPorId(id);
		if (eliminada) {
			return ResponseEntity.noContent().build();
		} else {
			return ResponseEntity.notFound().build();
		}
	}

}