package com.music.musicApi.business.mapper;


import com.music.musicApi.domain.dto.CancionDto;
import com.music.musicApi.domain.entity.Cancion;

import java.util.List;
import java.util.stream.Collectors;

public class CancionMapper {

    public static CancionDto toDto(Cancion entity) {
        CancionDto dto = new CancionDto();
        dto.setId(entity.getId());
        dto.setTitulo(entity.getTitulo());
        dto.setArtista(entity.getArtista());
        dto.setAlbum(entity.getAlbum());
        dto.setAnno(entity.getAnno());
        dto.setGenero(entity.getGenero());
        return dto;
    }

    public static Cancion toEntity(CancionDto dto) {
        Cancion entity = new Cancion();
        entity.setId(dto.getId()); // cuidado con esto si usas ID autogenerado
        entity.setTitulo(dto.getTitulo());
        entity.setArtista(dto.getArtista());
        entity.setAlbum(dto.getAlbum());
        entity.setAnno(dto.getAnno());
        entity.setGenero(dto.getGenero());
        return entity;
    }

    public static List<CancionDto> toDtoList(List<Cancion> entities) {
        return entities.stream().map(CancionMapper::toDto).collect(Collectors.toList());
    }

    public static List<Cancion> toEntityList(List<CancionDto> dtos) {
        return dtos.stream().map(CancionMapper::toEntity).collect(Collectors.toList());
    }
}