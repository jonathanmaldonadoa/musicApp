package com.music.musicApi.business.mapper;

import com.music.musicApi.domain.dto.ListaDeReproduccionDto;
import com.music.musicApi.domain.entity.ListaDeReproduccion;
import java.util.List;
import java.util.stream.Collectors;

public class ListaDeReproduccionMapper {
    public static ListaDeReproduccionDto toDto(ListaDeReproduccion entity) {
        ListaDeReproduccionDto dto = new ListaDeReproduccionDto();
        dto.setId(entity.getId());
        dto.setNombre(entity.getNombre());
        dto.setDescripcion(entity.getDescripcion());
        return dto;
    }

    public static ListaDeReproduccion toEntity(ListaDeReproduccionDto dto) {
        ListaDeReproduccion entity = new ListaDeReproduccion();
        entity.setId(dto.getId());
        entity.setNombre(dto.getNombre());
        entity.setDescripcion(dto.getDescripcion());
        return entity;
    }

    public static List<ListaDeReproduccionDto> toDtoList(List<ListaDeReproduccion> entities) {
        return entities.stream().map(ListaDeReproduccionMapper::toDto).collect(Collectors.toList());
    }

    public static List<ListaDeReproduccion> toEntityList(List<ListaDeReproduccionDto> dtos) {
        return dtos.stream().map(ListaDeReproduccionMapper::toEntity).collect(Collectors.toList());
    }
}
