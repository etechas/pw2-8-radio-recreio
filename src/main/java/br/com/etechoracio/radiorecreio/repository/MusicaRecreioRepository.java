package br.com.etechoracio.radiorecreio.repository;

import br.com.etechoracio.radiorecreio.entity.MusicaRecreio;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MusicaRecreioRepository extends JpaRepository<MusicaRecreio, Long> {
}