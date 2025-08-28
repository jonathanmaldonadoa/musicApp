package com.music.musicApi.persistence;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.music.musicApi.domain.entity.Cancion;

@Repository
public interface ICancionRepository extends JpaRepository<Cancion, Long> {
}