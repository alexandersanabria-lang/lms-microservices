package com.tecsup.lms.msinscripciones.service;

import com.tecsup.lms.msinscripciones.client.CursoClient;
import com.tecsup.lms.msinscripciones.client.UsuarioClient;
import com.tecsup.lms.msinscripciones.dto.CursoDTO;
import com.tecsup.lms.msinscripciones.dto.UsuarioDTO;
import com.tecsup.lms.msinscripciones.entity.Inscripcion;
import com.tecsup.lms.msinscripciones.repository.InscripcionRepository;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class InscripcionService {

    private final InscripcionRepository inscripcionRepository;
    private final UsuarioClient usuarioClient;
    private final CursoClient cursoClient;

    @Value("${app.mensajes.error-servicio:No fue posible consultar el servicio. Intente nuevamente.}")
    private String mensajeError;

    public List<Inscripcion> listar() {
        return inscripcionRepository.findAll();
    }

    public Inscripcion obtenerPorId(Long id) {
        return inscripcionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Inscripción no encontrada con id: " + id));
    }

    // Antes de inscribir, valida que usuario y curso existan (comunicación entre microservicios)
    public Inscripcion inscribir(Long usuarioId, Long cursoId) {
        UsuarioDTO usuario = consultarUsuario(usuarioId);
        CursoDTO curso = consultarCurso(cursoId);

        Inscripcion inscripcion = new Inscripcion();
        inscripcion.setUsuarioId(usuario.getId());
        inscripcion.setCursoId(curso.getId());
        return inscripcionRepository.save(inscripcion);
    }

    public Inscripcion actualizarAvance(Long id, Integer porcentaje) {
        Inscripcion inscripcion = obtenerPorId(id);
        inscripcion.setPorcentajeAvance(porcentaje);
        if (porcentaje >= 100) {
            inscripcion.setEstado(Inscripcion.EstadoInscripcion.COMPLETADO);
        } else if (porcentaje > 0) {
            inscripcion.setEstado(Inscripcion.EstadoInscripcion.EN_PROGRESO);
        }
        return inscripcionRepository.save(inscripcion);
    }

    public void eliminar(Long id) {
        inscripcionRepository.delete(obtenerPorId(id));
    }

    // ---- Comunicación resiliente con ms-usuarios ----
    @CircuitBreaker(name = "usuariosService", fallbackMethod = "fallbackUsuario")
    @Retry(name = "usuariosService")
    public UsuarioDTO consultarUsuario(Long usuarioId) {
        return usuarioClient.obtenerUsuario(usuarioId);
    }

    public UsuarioDTO fallbackUsuario(Long usuarioId, Throwable t) {
        throw new RuntimeException(mensajeError + " (ms-usuarios)");
    }

    // ---- Comunicación resiliente con ms-cursos ----
    @CircuitBreaker(name = "cursosService", fallbackMethod = "fallbackCurso")
    @Retry(name = "cursosService")
    public CursoDTO consultarCurso(Long cursoId) {
        return cursoClient.obtenerCurso(cursoId);
    }

    public CursoDTO fallbackCurso(Long cursoId, Throwable t) {
        throw new RuntimeException(mensajeError + " (ms-cursos)");
    }
}
