package dev.jkiakumbo.pricingengine.domain;

import java.time.LocalDate;
import java.util.Objects;

public class ZeroCouponBond implements Instrument {
    private final String id;
    private final double face;
    private final LocalDate maturity;
    private final String currency;

    public ZeroCouponBond(String id, double face, LocalDate maturity, String currency) {
        this.id = Objects.requireNonNull(id);
        this.face = face;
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

    public double face() {
        return face;
    }

    public String currency() {
        return currency;
    }
}
