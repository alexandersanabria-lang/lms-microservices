package com.tecsup.lms.msinscripciones.controller;

import com.tecsup.lms.msinscripciones.entity.Inscripcion;
import com.tecsup.lms.msinscripciones.service.InscripcionService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/inscripciones")
@RequiredArgsConstructor
public class InscripcionController {

    private final InscripcionService inscripcionService;

    @Value("${app.mensajes.bienvenida:Bienvenido}")
    private String mensajeBienvenida;

    @GetMapping("/ping")
    public String ping() {
        return mensajeBienvenida;
    }

    @GetMapping
    public List<Inscripcion> listar() {
        return inscripcionService.listar();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Inscripcion> obtener(@PathVariable Long id) {
        return ResponseEntity.ok(inscripcionService.obtenerPorId(id));
    }

    // body: { "usuarioId": 1, "cursoId": 2 }
    @PostMapping
    public ResponseEntity<Inscripcion> inscribir(@RequestBody Map<String, Long> body) {
        Inscripcion inscripcion = inscripcionService.inscribir(body.get("usuarioId"), body.get("cursoId"));
        return ResponseEntity.status(HttpStatus.CREATED).body(inscripcion);
    }

    // body: { "porcentaje": 50 }
    @PutMapping("/{id}/avance")
    public ResponseEntity<Inscripcion> actualizarAvance(@PathVariable Long id, @RequestBody Map<String, Integer> body) {
        return ResponseEntity.ok(inscripcionService.actualizarAvance(id, body.get("porcentaje")));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        inscripcionService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
