package com.example.primerlaboevaluado00016823.common;

import com.example.primerlaboevaluado00016823.domain.model.BOW;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class ListaBOW {

    private final List<BOW> BOWS;

    public ListaBOW() {
        BOWS = new ArrayList<>();
        BOWS.add(
                BOW.builder()
                        .id(1L)
                        .nombre_especimen("Licker")
                        .virus_base("T-Virus")
                        .nivel_peligro(1)
                        .punto_debil("Pie")
                        .estado_actual("Contenido")
                        .ubicacion_reportada("Laboratorio")
                        .ubicacion_brote_similar("D-11")
                        .build()
        );

        BOWS.add(
                BOW.builder()
                        .id(2L)
                        .nombre_especimen("Hunter")
                        .virus_base("G-Virus")
                        .nivel_peligro(2)
                        .punto_debil("Brazo")
                        .estado_actual("Eliminado")
                        .ubicacion_reportada("Comisaría")
                        .ubicacion_brote_similar("B-31")
                        .build()
        );

        BOWS.add(
                BOW.builder()
                        .id(3L)
                        .nombre_especimen("Tyrant")
                        .virus_base("Las plagas")
                        .nivel_peligro(3)
                        .punto_debil("Ojo")
                        .estado_actual("En libertad")
                        .ubicacion_reportada("Pueblo")
                        .ubicacion_brote_similar("A-43")
                        .build()
        );

        BOWS.add(
                BOW.builder()
                        .id(4L)
                        .nombre_especimen("Hunter")
                        .virus_base("Cadou")
                        .nivel_peligro(4)
                        .punto_debil("Cabeza")
                        .estado_actual("Contenido")
                        .ubicacion_reportada("Mansión")
                        .ubicacion_brote_similar("M-III")
                        .build()
        );

        BOWS.add(
                BOW.builder()
                        .id(5L)
                        .nombre_especimen("Tyrant")
                        .virus_base("Las plagas")
                        .nivel_peligro(5)
                        .punto_debil("Ojo")
                        .estado_actual("En libertad")
                        .ubicacion_reportada("Pueblo")
                        .ubicacion_brote_similar("I-25")
                        .build()
        );


    }

    public List<BOW> getBOWS() {
        return BOWS;
    }
}
