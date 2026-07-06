package com.tecsup.lms.msinscripciones.dto;

import lombok.Data;

@Data
public class CursoDTO {
    private Long id;
    private String titulo;
    private String descripcion;
    private String categoria;
    private String docente;
    private Integer duracionHoras;
    private boolean activo;
}
