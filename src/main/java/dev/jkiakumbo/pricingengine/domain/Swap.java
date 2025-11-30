package dev.jkiakumbo.pricingengine.domain;

import java.time.LocalDate;
import java.util.Objects;

public class Swap implements Instrument {
    private final String id;
    private final double notional;
    private final double fixedRate;
    private final int paymentsPerYer;
    private final LocalDate maturity;
    private final String currency;

    public Swap(String id, double notional, double fixedRate, int paymentsPerYer, LocalDate maturity, String currency) {
        this.id = Objects.requireNonNull(id);
        this.notional = notional;
        this.fixedRate = fixedRate;
        this.paymentsPerYer = paymentsPerYer;
        this.maturity = Objects.requireNonNull(maturity);
        this.currency = currency;
    }

    @Override
    public String id() {
        return this.id;
    }

    @Override
    public LocalDate maturity() {
        return this.maturity;
    }

    public double notional() {
        return notional;
    }

    public double fixedRate() {
        return fixedRate;
    }

    public int paymentsPerYer() {
        return paymentsPerYer;
    }

    public String currency() {
        return currency;
    }
}
