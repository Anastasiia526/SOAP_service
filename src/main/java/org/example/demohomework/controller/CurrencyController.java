package org.example.demohomework.controller;

import org.example.demohomework.dao.CurrencyDao;
import org.example.demohomework.model.Currency;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/rates")
public class CurrencyController {

    private final CurrencyDao currencyDao;

    public CurrencyController(CurrencyDao currencyDao) {
        this.currencyDao = currencyDao;
    }

    @GetMapping
    public List<Currency> getCurrencies() {
        return currencyDao.getSelectedCurrencies();
    }
}
