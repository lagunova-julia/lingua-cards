package com.linguacards.app.repository;

import com.linguacards.app.repository.entity.WordEntity;
import lombok.AllArgsConstructor;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
@AllArgsConstructor
public class WordRepository {

private final NamedParameterJdbcTemplate jdbcTemplate;

    public List<WordEntity> findAll() {
        String sql = "SELECT * FROM words";

        RowMapper<WordEntity> rowMapper = (rs, rowNum) ->
                new WordEntity(
                        rs.getLong("id"),
                        rs.getString("text"),
                        rs.getLong("language_id")
                );

        return jdbcTemplate.query(sql, rowMapper);
    }

    public Optional<WordEntity> findRandomWordByLanguage(String fromLangCode, String toLangCode) {
        String sql = """
                SELECT w.* FROM words w
                JOIN languages l ON w.language_id = l.id
                WHERE l.code = :fromLangCode
                AND EXISTS (
                    SELECT 1 FROM translations t
                    JOIN languages l2 ON t.language_id = l2.id
                    WHERE t.word_id = w.id AND l2.code = :toLangCode
                )
                ORDER BY RANDOM()
                LIMIT 1
        """;

        Map<String, Object> params = Map.of(
                "fromLangCode", fromLangCode,
                "toLangCode", toLangCode
        );

        RowMapper<WordEntity> rowMapper = (rs, rowNum) ->
                new WordEntity(
                        rs.getLong("id"),
                        rs.getString("text"),
                        rs.getLong("language_id")
                );

        List<WordEntity> result = jdbcTemplate.query(sql, params, rowMapper);

        return result.stream().findFirst();
    }
}
