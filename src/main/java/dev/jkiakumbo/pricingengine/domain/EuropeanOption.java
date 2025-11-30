package dev.jkiakumbo.pricingengine.domain;

import java.time.LocalDate;
import java.util.Objects;

public class EuropeanOption implements Instrument{
    private final String id;
    private final String underlying;
    private final double strike;
    private final Type type;
    private final LocalDate maturity;
    private final double notional;

    public EuropeanOption(String id, String underlying, double strike, Type type, LocalDate maturity, double notional) {
        this.id = Objects.requireNonNull(id);
        this.underlying = underlying;
        this.strike = strike;
        this.type = type;
        this.maturity = Objects.requireNonNull(maturity);
        this.notional = notional;
    }

    @Override
    public String id() {
        return this.id;
    }

    @Override
    public LocalDate maturity() {
        return this.maturity;
    }

    public String underlying() {
        return underlying;
    }

    public double strike() {
        return strike;
    }

    public Type type() {
        return type;
    }

    public double notional() {
        return notional;
    }

    public enum Type {
        CALL,
        PUT
    }
}
