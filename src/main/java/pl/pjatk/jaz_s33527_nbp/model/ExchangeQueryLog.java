package pl.pjatk.jaz_s33527_nbp.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
public class ExchangeQueryLog {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String currency;
    private LocalDate startDate;
    private LocalDate endDate;
    private Double calculatedAverageRate;
    private LocalDateTime queryTimestamp;

    public ExchangeQueryLog() {
    }

    public ExchangeQueryLog(String currency, LocalDate startDate, LocalDate endDate, Double calculatedAverageRate, LocalDateTime queryTimestamp) {
        this.currency = currency;
        this.startDate = startDate;
        this.endDate = endDate;
        this.calculatedAverageRate = calculatedAverageRate;
        this.queryTimestamp = queryTimestamp;
    }

    public Long getId() {
        return id;
    }

    public String getCurrency() {
        return currency;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public Double getCalculatedAverageRate() {
        return calculatedAverageRate;
    }

    public LocalDateTime getQueryTimestamp() {
        return queryTimestamp;
    }
}
