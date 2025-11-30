package dev.jkiakumbo.pricingengine.pricer.equity;

import dev.jkiakumbo.pricingengine.domain.Equity;
import dev.jkiakumbo.pricingengine.marketdata.MarketDataProvider;
import dev.jkiakumbo.pricingengine.pricer.Pricer;
import dev.jkiakumbo.pricingengine.pricer.PricingException;
import dev.jkiakumbo.pricingengine.service.PriceResult;
import dev.jkiakumbo.pricingengine.service.PricingContext;

public class EquitySpotPricer implements Pricer<Equity> {
    @Override
    public PriceResult price(Equity instrument, PricingContext context) throws PricingException {
        MarketDataProvider marketData = context.marketData();
        double spot = marketData.spotPrice(instrument.ticker()).orElseThrow(() -> new PricingException("Missing spot price for " + instrument.ticker()));
        double value = spot * instrument.quantity();
        return new PriceResult(value, instrument.currency());
    }
}
