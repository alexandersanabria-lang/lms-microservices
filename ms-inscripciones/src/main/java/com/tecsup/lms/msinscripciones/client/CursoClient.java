package com.tecsup.lms.msinscripciones.client;

import com.tecsup.lms.msinscripciones.dto.CursoDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "ms-cursos")
public interface CursoClient {

    @GetMapping("/api/cursos/{id}")
    CursoDTO obtenerCurso(@PathVariable("id") Long id);
}
