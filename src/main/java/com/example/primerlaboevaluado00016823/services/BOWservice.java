package com.example.primerlaboevaluado00016823.services;

import com.example.primerlaboevaluado00016823.domain.model.BOW;
import com.example.primerlaboevaluado00016823.repositories.BOWrepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

//Enviar al correo 00146322

@Service
@RequiredArgsConstructor
public class BOWservice {
    private final BOWrepository repository;

    public List<BOW> getBOWSByBaseVirus(String virus) {
        return repository.getBOWS().stream()
                .filter( BOW -> BOW.getVirus_base().equals(virus))
                .toList();
    }

    public List<BOW> getBOWSByCurrentState(String state) {
        return repository.getBOWS().stream()
                .filter( BOW -> BOW.getEstado_actual().equals(state))
                .toList();
    }

    public List<String> getFreeUniqueViruses() {
        return repository.getBOWS().stream()
                .filter(BOW -> BOW.getEstado_actual().equals("En libertad"))
                .map(BOW::getVirus_base)
                .distinct()
                .toList();
    }
}
