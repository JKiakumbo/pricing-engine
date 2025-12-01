package dev.jkiakumbo.pricingengine.pricer.commodity;

import dev.jkiakumbo.pricingengine.domain.Commodity;
import dev.jkiakumbo.pricingengine.marketdata.MarketDataProvider;
import dev.jkiakumbo.pricingengine.pricer.Pricer;
import dev.jkiakumbo.pricingengine.pricer.PricingException;
import dev.jkiakumbo.pricingengine.service.PriceResult;
import dev.jkiakumbo.pricingengine.service.PricingContext;

import java.time.temporal.ChronoUnit;

public class CommodityFuturePricer implements Pricer<Commodity> {
    private final double storageCost;
    private final double convenienceYield;

    public CommodityFuturePricer(double storageCost, double convenienceYield) {
        this.storageCost = storageCost;
        this.convenienceYield = convenienceYield;
    }

    @Override
    public PriceResult price(Commodity instrument, PricingContext context) throws PricingException {
        MarketDataProvider marketData = context.marketData();
        double spot = marketData.spotPrice(instrument.symbol()).orElseThrow(() -> new PricingException("Missing spot"));
        double r = marketData.interestRate(instrument.currency(), context.valuationDate()).orElseThrow(() -> new PricingException("Missing rate"));
        double t = Math.max(0.0, ChronoUnit.DAYS.between(context.valuationDate(), instrument.maturity()));
        double forward = spot * Math.exp((r + storageCost - convenienceYield) * t);
        double value = forward * instrument.contractSize();
        return new PriceResult(value, instrument.currency());
    }
}
