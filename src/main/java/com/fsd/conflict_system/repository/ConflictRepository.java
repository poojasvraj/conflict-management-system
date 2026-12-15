package com.fsd.conflict_system.repository;

import com.fsd.conflict_system.model.ConflictHistory;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface ConflictRepository
        extends MongoRepository<ConflictHistory, String> {

    List<ConflictHistory> findAllByOrderByCreatedAtDesc();
}