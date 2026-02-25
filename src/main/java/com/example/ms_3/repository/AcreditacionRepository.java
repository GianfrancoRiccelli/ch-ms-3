package com.example.ms_3.repository;

import com.example.ms_3.model.Acreditacion;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AcreditacionRepository extends MongoRepository<Acreditacion, String> {
}
