package com.serratec.music.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.serratec.music.entity.Artista;
@Repository
public interface ArtistaRepository extends JpaRepository<Artista, Long>{

}
