package com.example.primerlaboevaluado00016823.common;

import com.example.primerlaboevaluado00016823.domain.model.BOW;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class BowPrinter {
    public void printBOWS(List<BOW> bows){
        bows.forEach(
                bow -> System.out.println(
                        "[S.T.A.R.S-REPORT] Nombre: " + bow.getNombre_especimen() + " | "
                        + "Nivel de peligro: " + bow.getNivel_peligro() + " | "
                        + "Punto débil: " + bow.getPunto_debil()
                )
        );
    }

    public void printViruses(List<String> viruses){
        viruses.forEach(
                System.out::println
        );
    }
}
