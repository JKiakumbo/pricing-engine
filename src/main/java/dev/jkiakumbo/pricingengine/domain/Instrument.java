package dev.jkiakumbo.pricingengine.domain;

import java.time.LocalDate;

public interface Instrument {
    String id();
    LocalDate maturity();
}
