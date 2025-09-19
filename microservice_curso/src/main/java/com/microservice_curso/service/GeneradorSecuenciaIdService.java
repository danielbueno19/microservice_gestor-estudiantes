package com.microservice_curso.service;

import com.microservice_curso.entity.TablaSecuenciaId;
import lombok.RequiredArgsConstructor;
import org.springframework.data.mongodb.core.FindAndModifyOptions;
import org.springframework.data.mongodb.core.MongoOperations;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.stereotype.Service;

import java.util.Objects;

@Service
@RequiredArgsConstructor
public class GeneradorSecuenciaIdService {
    private final MongoOperations mongoOperations;

    public Long generarSecuenciaId(String nombreSecuencia){
        TablaSecuenciaId contador = mongoOperations.findAndModify(
                Query.query(Criteria.where("_id").is(nombreSecuencia)),
                new Update().inc("secuencia", 1),
                FindAndModifyOptions.options().returnNew(true).upsert(true),
                TablaSecuenciaId.class
        );
        return Objects.isNull(contador) || Objects.isNull(contador.getSecuencia()) ? 1 : contador.getSecuencia();
    }
}
