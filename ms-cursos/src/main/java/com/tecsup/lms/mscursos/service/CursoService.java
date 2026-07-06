package com.tecsup.lms.mscursos.service;

import com.tecsup.lms.mscursos.entity.Contenido;
import com.tecsup.lms.mscursos.entity.Curso;
import com.tecsup.lms.mscursos.repository.ContenidoRepository;
import com.tecsup.lms.mscursos.repository.CursoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CursoService {

    private final CursoRepository cursoRepository;
    private final ContenidoRepository contenidoRepository;

    public List<Curso> listar() {
        return cursoRepository.findAll();
    }

    public Curso obtenerPorId(Long id) {
        return cursoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Curso no encontrado con id: " + id));
    }

    public Curso crear(Curso curso) {
        return cursoRepository.save(curso);
    }

    public Curso actualizar(Long id, Curso datos) {
        Curso curso = obtenerPorId(id);
        curso.setTitulo(datos.getTitulo());
        curso.setDescripcion(datos.getDescripcion());
        curso.setCategoria(datos.getCategoria());
        curso.setDocente(datos.getDocente());
        curso.setDuracionHoras(datos.getDuracionHoras());
        curso.setActivo(datos.isActivo());
        return cursoRepository.save(curso);
    }

    public void eliminar(Long id) {
        cursoRepository.delete(obtenerPorId(id));
    }

    public List<Contenido> listarContenidos(Long cursoId) {
        return contenidoRepository.findByCursoIdOrderByOrdenAsc(cursoId);
    }

    public Contenido agregarContenido(Long cursoId, Contenido contenido) {
        Curso curso = obtenerPorId(cursoId);
        contenido.setCurso(curso);
        return contenidoRepository.save(contenido);
    }
}
