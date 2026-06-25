package pl.pjatk.jaz_s33527_nbp.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import pl.pjatk.jaz_s33527_nbp.model.ExchangeQueryLog;
import pl.pjatk.jaz_s33527_nbp.model.NbpResponse;
import pl.pjatk.jaz_s33527_nbp.repository.ExchangeQueryLogRepository;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Service
public class ExchangeRateService {

    private final RestTemplate restTemplate;
    private final ExchangeQueryLogRepository repository;

    public ExchangeRateService(RestTemplate restTemplate, ExchangeQueryLogRepository repository) {
        this.restTemplate = restTemplate;
        this.repository = repository;
    }

    public Double calculateAverageRate(String currency, LocalDate startDate, LocalDate endDate) {
        String url = String.format("http://api.nbp.pl/api/exchangerates/rates/a/%s/%s/%s/?format=json",
                currency, startDate.toString(), endDate.toString());

        NbpResponse response = restTemplate.getForObject(url, NbpResponse.class);

        if (response == null || response.getRates() == null || response.getRates().isEmpty()) {
            throw new RuntimeException("Brak danych z NBP dla podanego zapytania.");
        }

        double sum = 0.0;
        for (NbpResponse.Rate rate : response.getRates()) {
            sum += rate.getMid();
        }
        double averageRate = sum / response.getRates().size();

        ExchangeQueryLog log = new ExchangeQueryLog(
                currency.toUpperCase(),
                startDate,
                endDate,
                averageRate,
                LocalDateTime.now()
        );
        repository.save(log);
        return averageRate;
    }
}
