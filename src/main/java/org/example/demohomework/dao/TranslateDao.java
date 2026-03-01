package org.example.demohomework.dao;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.Map;

@Repository
public class TranslateDao {

    private final JdbcTemplate jdbcTemplate;
    private Map<String, String> dictionary = new HashMap<>();

    @Autowired
    public TranslateDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @PostConstruct
    private void loadDictionary() {
        String sql = "select ua_word, en_word from translateinfo";

        dictionary = jdbcTemplate.query(sql, rs -> {
                Map<String, String> map = new HashMap<>();
        while (rs.next()) {
        map.put(rs.getString("ua_word").toLowerCase(), rs.getString("en_word"));
        }
        return map;
        });

    }

    public String translate(String ua_word) {
        return dictionary.get(ua_word.toLowerCase());
    }

}
