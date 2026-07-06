package com.tecsup.lms.mscursos.repository;

import com.tecsup.lms.mscursos.entity.Curso;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CursoRepository extends JpaRepository<Curso, Long> {
}
