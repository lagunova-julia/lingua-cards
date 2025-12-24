package com.linguacards.app.repository;

import com.linguacards.app.entity.WordEntity;
import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface WordRepository extends CrudRepository<WordEntity, Long> {
//    List<WordEntity> findByLanguageId(Long languageId);
//    Optional<WordEntity> findByTextAndLanguageId(String text, Long languageId);
//    boolean existsByTextAndLanguageId(String text, Long languageId);
    @Override
    List<WordEntity> findAll();

    @Query("""
    SELECT w.* FROM words w
    WHERE w.language_id = 1  -- русский
    AND EXISTS (
        SELECT 1 FROM translations t
        WHERE t.word_id = w.id AND t.language_id = 2  -- французский
    )
    ORDER BY RANDOM()
    LIMIT 1
    """)
    Optional<WordEntity> findRandomRussianWordWithFrenchTranslation();
}
