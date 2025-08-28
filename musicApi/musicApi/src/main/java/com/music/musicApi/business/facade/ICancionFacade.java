package com.music.musicApi.business.facade;

import java.util.List;
import java.util.Optional;

import com.music.musicApi.domain.dto.CancionDto;

public interface ICancionFacade {

	public List<CancionDto> listarTodas();

	public CancionDto crear(CancionDto cancion);

	public Optional<CancionDto> obtenerPorId(Long id);

	public void eliminarPorId(Long id);

}
