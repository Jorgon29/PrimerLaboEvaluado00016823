package com.example.primerlaboevaluado00016823.repositories;

import com.example.primerlaboevaluado00016823.common.ListaBOW;
import com.example.primerlaboevaluado00016823.domain.model.BOW;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class BOWrepository {
    private final ListaBOW listaBOW;

    public List<BOW> getBOWS() {
        return listaBOW.getBOWS();
    }
}
