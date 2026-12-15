package com.fsd.conflict_system.repository;

import com.fsd.conflict_system.model.SharedRecord;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface RecordRepository
        extends MongoRepository<SharedRecord, String> {

}