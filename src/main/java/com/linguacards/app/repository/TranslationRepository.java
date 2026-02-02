package com.linguacards.app.repository;

import com.linguacards.app.repository.entity.TranslationEntity;
import lombok.AllArgsConstructor;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
@AllArgsConstructor
public class TranslationRepository {
    private final NamedParameterJdbcTemplate jdbcTemplate;

    public Optional<TranslationEntity> findByWordIdAndLanguage(Long wordId, String languageCode) {
        String sql = """
                SELECT t.* FROM translations t
                JOIN languages l ON t.language_id = l.id
                WHERE t.word_id = :wordId
                AND l.code = :languageCode
            """;

        Map<String, Object> params = Map.of(
                "wordId", wordId,
                "languageCode", languageCode
        );

        RowMapper<TranslationEntity> rowMapper = (rs, rowNum) ->
                new TranslationEntity(
                        rs.getLong("id"),
                        rs.getString("text"),
                        rs.getLong("language_id"),
                        rs.getLong("word_id")
                );

        List<TranslationEntity> result = jdbcTemplate.query(sql, params, rowMapper);

        return result.stream().findFirst();
    }

    public List<TranslationEntity> findByWordId(Long wordId) {
        String sql = "SELECT * FROM translations WHERE word_id = :wordId";

        Map<String, Object> params = Map.of("wordId", wordId);

        RowMapper<TranslationEntity> rowMapper = (rs, rowNum) ->
                new TranslationEntity(
                        rs.getLong("id"),
                        rs.getString("text"),
                        rs.getLong("language_id"),
                        rs.getLong("word_id")
                );

        return jdbcTemplate.query(sql, params, rowMapper);
    }

}
