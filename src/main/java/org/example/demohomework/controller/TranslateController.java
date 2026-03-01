package org.example.demohomework.controller;

import org.apache.catalina.connector.Response;
import org.example.demohomework.dao.TranslateDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/translate")
public class TranslateController {

    private final TranslateDao translateDao;

    @Autowired
    public TranslateController(TranslateDao translateDao) {
        this.translateDao = translateDao;
    }


    @GetMapping
    public ResponseEntity<?> translate(@RequestParam String word){
        String translation = translateDao.translate(word);

        if(translation==null){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", "Word not found"));
        }
        return ResponseEntity.ok(Map.of("translation",translation));
    }
}
