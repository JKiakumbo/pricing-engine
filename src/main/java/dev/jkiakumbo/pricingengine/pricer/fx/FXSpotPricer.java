package dev.jkiakumbo.pricingengine.pricer.fx;

import dev.jkiakumbo.pricingengine.domain.FXPair;
import dev.jkiakumbo.pricingengine.marketdata.MarketDataProvider;
import dev.jkiakumbo.pricingengine.pricer.Pricer;
import dev.jkiakumbo.pricingengine.pricer.PricingException;
import dev.jkiakumbo.pricingengine.service.PriceResult;
import dev.jkiakumbo.pricingengine.service.PricingContext;

import java.util.Optional;

public class FXSpotPricer implements Pricer<FXPair> {
    @Override
    public PriceResult price(FXPair instrument, PricingContext context) throws PricingException {
        MarketDataProvider marketData = context.marketData();
        Optional<Double> maybeSpot = marketData.fxSpot(instrument.baseCurrency(), instrument.quoteCurrency());
        double spot = maybeSpot.orElseThrow(() -> new PricingException("Missing spot for " + instrument.baseCurrency() + "/" + instrument.quoteCurrency()));
        double value = spot * instrument.notional();
        return new PriceResult(value, instrument.quoteCurrency());
    }
}
