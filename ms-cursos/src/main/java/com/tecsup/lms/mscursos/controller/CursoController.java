package com.tecsup.lms.mscursos.controller;

import com.tecsup.lms.mscursos.entity.Contenido;
import com.tecsup.lms.mscursos.entity.Curso;
import com.tecsup.lms.mscursos.service.CursoService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cursos")
@RequiredArgsConstructor
public class CursoController {

    private final CursoService cursoService;

    @Value("${app.mensajes.bienvenida:Bienvenido}")
    private String mensajeBienvenida;

    @GetMapping("/ping")
    public String ping() {
        return mensajeBienvenida;
    }

    @GetMapping
    public List<Curso> listar() {
        return cursoService.listar();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Curso> obtener(@PathVariable Long id) {
        return ResponseEntity.ok(cursoService.obtenerPorId(id));
    }

    @PostMapping
    public ResponseEntity<Curso> crear(@RequestBody Curso curso) {
        return ResponseEntity.status(HttpStatus.CREATED).body(cursoService.crear(curso));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Curso> actualizar(@PathVariable Long id, @RequestBody Curso curso) {
        return ResponseEntity.ok(cursoService.actualizar(id, curso));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        cursoService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}/contenidos")
    public List<Contenido> listarContenidos(@PathVariable Long id) {
        return cursoService.listarContenidos(id);
    }

    @PostMapping("/{id}/contenidos")
    public ResponseEntity<Contenido> agregarContenido(@PathVariable Long id, @RequestBody Contenido contenido) {
        return ResponseEntity.status(HttpStatus.CREATED).body(cursoService.agregarContenido(id, contenido));
    }
}
