package com.example.primerlaboevaluado00016823.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@Builder
@NoArgsConstructor
public class BOW {
    private long id;
    private String nombre_especimen;
    private String virus_base;
    private int nivel_peligro;
    private String punto_debil;
    private String estado_actual;
    private String ubicacion_reportada;
    private String ubicacion_brote_similar;
}
