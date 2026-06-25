package pl.pjatk.jaz_s33527_nbp.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import pl.pjatk.jaz_s33527_nbp.service.ExchangeRateService;

import java.time.LocalDate;

@RestController
@RequestMapping("/api/exchange-rates")
@Tag(name = "Exchange Rate API", description = "Zwraca średni kurs waluty z podanego przedziału czasowego")
class ExchangeRateController {
    private final ExchangeRateService exchangeRateService;

    public ExchangeRateController(ExchangeRateService exchangeRateService) {
        this.exchangeRateService = exchangeRateService;
    }

    @GetMapping("/average")
    @Operation(summary = "Oblicz średni kurs", description = "Pobiera dane z API NBP, wylicza średni kurs dla przedziału dat i zapisuje zapytanie w bazie.")
    public ResponseEntity<Double> getAverageExchangeRate(
            @Parameter(description = "Kod waluty (np. USD, EUR)", required = true)
            @RequestParam String currency,

            @Parameter(description = "Data początkowa w formacie YYYY-MM-DD", required = true)
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,

            @Parameter(description = "Data końcowa w formacie YYYY-MM-DD", required = true)
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {
        Double averageRate = exchangeRateService.calculateAverageRate(currency, startDate, endDate);
        return ResponseEntity.ok(averageRate);
    }
}
