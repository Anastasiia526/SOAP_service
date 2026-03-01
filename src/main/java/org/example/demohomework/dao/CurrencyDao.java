package org.example.demohomework.dao;

import org.example.demohomework.model.Currency;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Repository
public class CurrencyDao {

    private final String NBU_URL = "https://bank.gov.ua/NBUStatService/v1/statdirectory/exchange?json";
    private final RestTemplate restTemplate = new RestTemplate();


    public List<Currency> getCurrencies() {
        Currency[] response = restTemplate.getForObject(NBU_URL, Currency[].class);
        return Arrays.asList(response);
    }

    public List<Currency> getSelectedCurrencies() {
        return getCurrencies().stream().
                filter(rate -> rate.getCc().equals("USD") ||
                        rate.getCc().equals("EUR") ||
                        rate.getCc().equals("GBP"))
                .collect(Collectors.toList());
    }


}
