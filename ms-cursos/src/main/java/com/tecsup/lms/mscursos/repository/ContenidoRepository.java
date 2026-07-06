package com.tecsup.lms.mscursos.repository;

import com.tecsup.lms.mscursos.entity.Contenido;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ContenidoRepository extends JpaRepository<Contenido, Long> {
    List<Contenido> findByCursoIdOrderByOrdenAsc(Long cursoId);
}
