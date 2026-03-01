package org.example.demohomework.model;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
public class TranslateWords {

    private Integer id;

    private String en_word;
    private String ua_word;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getEn_word() {
        return en_word;
    }

    public void setEn_word(String en_word) {
        this.en_word = en_word;
    }

    public String getUa_word() {
        return ua_word;
    }

    public void setUa_word(String ua_word) {
        this.ua_word = ua_word;
    }
}
