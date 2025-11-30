package dev.jkiakumbo.pricingengine.domain;

import java.time.LocalDate;
import java.util.Objects;

public class CouponBond implements Instrument {
    private final String id;
    private final double face;
    private final double coupon;
    private final int couponsPerYer;
    private final LocalDate maturity;
    private final String currency;

    public CouponBond(String id, double face, double coupon, int couponsPerYer, LocalDate maturity, String currency) {
        this.id = Objects.requireNonNull(id);
        this.face = face;
        this.coupon = coupon;
        this.couponsPerYer = couponsPerYer;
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

    public double coupon() {
        return coupon;
    }

    public int couponsPerYer() {
        return couponsPerYer;
    }

    public String currency() {
        return currency;
    }
}
