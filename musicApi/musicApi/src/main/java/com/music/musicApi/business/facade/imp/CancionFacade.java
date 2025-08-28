package com.music.musicApi.business.facade.imp;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.music.musicApi.business.facade.ICancionFacade;
import com.music.musicApi.business.mapper.CancionMapper;
import com.music.musicApi.business.services.ICancionService;
import com.music.musicApi.domain.dto.CancionDto;
import com.music.musicApi.domain.entity.Cancion;

@Service
public class CancionFacade implements ICancionFacade {

	private final ICancionService service;

	public CancionFacade(ICancionService service) {
		this.service = service;
	}

	@Override
	public List<CancionDto> listarTodas() {
		return CancionMapper.toDtoList(service.listarTodas());
	}

	@Override
	public CancionDto crear(CancionDto cancion) {
		Cancion entity = CancionMapper.toEntity(cancion);
		Cancion created = service.crear(entity);
		return CancionMapper.toDto(created);
	}

	@Override
	public Optional<CancionDto> obtenerPorId(Long id) {
		Optional<Cancion> entityOpt = service.obtenerPorId(id);
		return entityOpt.map(CancionMapper::toDto);
	}

	@Override
	public void eliminarPorId(Long id) {
		service.eliminarPorId(id);

	}

}