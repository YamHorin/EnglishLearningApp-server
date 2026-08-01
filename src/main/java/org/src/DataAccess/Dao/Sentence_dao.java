package org.src.DataAccess.Dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.src.DataAccess.Entities.SentenceEntity;

import java.util.Optional;

public interface Sentence_dao extends JpaRepository<SentenceEntity, String> {
    public Optional<SentenceEntity> findByID(@Param("id") String objectID);

}
