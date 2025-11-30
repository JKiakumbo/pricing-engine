package dev.jkiakumbo.pricingengine.pricer;

import dev.jkiakumbo.pricingengine.domain.Instrument;
import dev.jkiakumbo.pricingengine.service.PriceResult;
import dev.jkiakumbo.pricingengine.service.PricingContext;

public interface Pricer <T extends Instrument> {
    PriceResult price(T instrument, PricingContext context) throws PricingException;
}
