package com.linguacards.app.repository;

import com.linguacards.app.repository.entity.LanguageEntity;
import lombok.AllArgsConstructor;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
@AllArgsConstructor
public class LanguageRepository {
    private final NamedParameterJdbcTemplate jdbcTemplate;

    public List<LanguageEntity> findAll() {
        String sql = "SELECT * FROM languages";

        RowMapper<LanguageEntity> rowMapper = (rs, rowNum) ->
                new LanguageEntity(
                        rs.getLong("id"),
                        rs.getString("code"),
                        rs.getString("name")
                );

        return jdbcTemplate.query(sql, rowMapper);
    }

    public Optional<LanguageEntity> findById(Long id) {
        String sql = "SELECT * FROM languages WHERE id = :id";
        Map<String, Object> params = Map.of("id", id);

        RowMapper<LanguageEntity> rowMapper = (rs, rowNum) ->
                new LanguageEntity(
                        rs.getLong("id"),
                        rs.getString("code"),
                        rs.getString("name")
                );

        List<LanguageEntity> result = jdbcTemplate.query(sql, params, rowMapper);
        return result.stream().findFirst();
    }
}
