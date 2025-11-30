package dev.jkiakumbo.pricingengine.service;

import java.time.Instant;
import java.util.Objects;

public final class PriceResult {
    private final double price;
    private final Instant timestamp;
    private final String currency;

    public PriceResult(double price, String currency) {
        this.price = price;
        this.currency = Objects.requireNonNull(currency);
        this.timestamp = Instant.now();
    }

    public double price() {
        return price;
    }

    public Instant timestamp() {
        return timestamp;
    }

    public String currency() {
        return currency;
    }
}
