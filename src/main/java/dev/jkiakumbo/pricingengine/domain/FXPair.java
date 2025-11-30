package dev.jkiakumbo.pricingengine.domain;

import java.time.LocalDate;
import java.util.Objects;

public class FXPair  implements Instrument{
    private final String id;
    private final String baseCurrency;
    private final String quoteCurrency;
    private final LocalDate maturity;
    private final double notional;
    private final double rate;

    public FXPair(String id, String baseCurrency, String quoteCurrency, LocalDate maturity, double notional, double rate) {
        this.id = Objects.requireNonNull(id);
        this.baseCurrency = baseCurrency;
        this.quoteCurrency = quoteCurrency;
        this.maturity = Objects.requireNonNull(maturity);
        this.notional = notional;
        this.rate = rate;
    }

    @Override
    public String id() {
        return this.id;
    }

    @Override
    public LocalDate maturity() {
        return this.maturity;
    }

    public String baseCurrency() {
        return baseCurrency;
    }

    public String quoteCurrency() {
        return quoteCurrency;
    }

    public double notional() {
        return notional;
    }

    public double rate() {
        return rate;
    }
}
