package com.music.musicApi.presentacion.controller;


import java.util.List;

import org.springframework.web.bind.annotation.*;
import org.springframework.security.access.prepost.PreAuthorize;

import com.music.musicApi.business.facade.ICancionFacade;
import com.music.musicApi.domain.dto.CancionDto;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(name = "Canciones", description = "Operaciones relacionadas con canciones")
@RestController
@RequestMapping("/api/canciones")
public class CancionController {

    private final ICancionFacade service;
    
    public CancionController(ICancionFacade service) {
        this.service = service;
    }

    @Operation(summary = "Listar todas las canciones")
    @ApiResponse(responseCode = "200", description = "Listado obtenido correctamente")
    @PreAuthorize("isAuthenticated()")
    @GetMapping
    public List<CancionDto> listar() {
        return service.listarTodas();
    }

    @Operation(summary = "Crear una nueva canción")
    @ApiResponses({
        @ApiResponse(responseCode = "201", description = "Canción creada exitosamente"),
        @ApiResponse(responseCode = "400", description = "Datos inválidos")
    })
    @PreAuthorize("isAuthenticated()")
    @PostMapping
    public CancionDto crear(@RequestBody CancionDto cancion) {
        return service.crear(cancion);
    }

    @Operation(summary = "Obtener una canción por ID")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Canción encontrada"),
        @ApiResponse(responseCode = "404", description = "Canción no encontrada")
    })
    @GetMapping("/{id}")
    public CancionDto obtenerPorId(
        @Parameter(description = "ID de la canción", example = "1")
        @PathVariable Long id
    ) {
        return service.obtenerPorId(id).orElse(null);
    }

    @Operation(summary = "Eliminar una canción por ID")
    @ApiResponses({
        @ApiResponse(responseCode = "204", description = "Canción eliminada"),
        @ApiResponse(responseCode = "404", description = "Canción no encontrada")
    })
    @DeleteMapping("/{id}")
    public void eliminar(@Parameter(description = "ID de la canción", example = "1") @PathVariable Long id) {
        service.eliminarPorId(id);
    }
}