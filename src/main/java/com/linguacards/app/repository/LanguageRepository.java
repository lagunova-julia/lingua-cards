package com.linguacards.app.repository;

import com.linguacards.app.entity.LanguageEntity;
import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface LanguageRepository extends CrudRepository<LanguageEntity, Long> {
//    @Query("SELECT * FROM languages WHERE code = :code")
//    Optional<LanguageEntity> findByCode(String code);

    List<LanguageEntity> findAll();

    @Query("SELECT * FROM languages WHERE code = :code")
    Optional<LanguageEntity> findByCode(@Param("code") String code);
}
