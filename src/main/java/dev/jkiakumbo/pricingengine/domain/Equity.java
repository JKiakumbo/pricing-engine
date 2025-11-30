package dev.jkiakumbo.pricingengine.domain;

import java.time.LocalDate;
import java.util.Objects;

public class Equity implements Instrument {
    private final String id;
    private final String ticker;
    private final double quantity;
    private final String currency;
    private final LocalDate maturity;

    public Equity(String id, String ticker, double quantity, String currency, LocalDate maturity) {
        this.id = Objects.requireNonNull(id);
        this.ticker = ticker;
        this.quantity = quantity;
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

    public String ticker() {
        return ticker;
    }

    public double quantity() {
        return quantity;
    }

    public String currency() {
        return currency;
    }
}
