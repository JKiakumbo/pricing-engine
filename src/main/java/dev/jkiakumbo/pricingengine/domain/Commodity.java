package dev.jkiakumbo.pricingengine.domain;

import java.time.LocalDate;
import java.util.Objects;

public class Commodity implements Instrument {
    private final String id;
    private final String symbol;
    private final double contractSize;
    private final String currency;
    private final LocalDate maturity;

    public Commodity(String id, String symbol, double contractSize, String currency, LocalDate maturity) {
        this.id = Objects.requireNonNull(id);
        this.symbol = symbol;
        this.contractSize = contractSize;
        this.currency = currency;
        this.maturity = Objects.requireNonNull(maturity);
    }

    @Override
    public String id() {
        return this.id;
    }

    @Override
    public LocalDate maturity() {
        return this.maturity;
    }

    public String symbol() {
        return symbol;
    }

    public double contractSize() {
        return contractSize;
    }

    public String currency() {
        return currency;
    }
}
