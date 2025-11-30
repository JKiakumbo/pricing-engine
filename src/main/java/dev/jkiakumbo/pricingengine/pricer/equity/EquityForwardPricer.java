package dev.jkiakumbo.pricingengine.pricer.equity;

import dev.jkiakumbo.pricingengine.domain.Equity;
import dev.jkiakumbo.pricingengine.marketdata.MarketDataProvider;
import dev.jkiakumbo.pricingengine.pricer.Pricer;
import dev.jkiakumbo.pricingengine.pricer.PricingException;
import dev.jkiakumbo.pricingengine.service.PriceResult;
import dev.jkiakumbo.pricingengine.service.PricingContext;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class EquityForwardPricer implements Pricer<Equity> {
    @Override
    public PriceResult price(Equity instrument, PricingContext context) throws PricingException {
        MarketDataProvider marketData = context.marketData();
        double spot = marketData.spotPrice(instrument.ticker()).orElseThrow(() -> new PricingException("Missing spot for " + instrument.ticker()));
        LocalDate today = context.valuationDate();
        double t = Math.max(0.0, ChronoUnit.DAYS.between(today, instrument.maturity())) / 365.0;
        double r = marketData.interestRate(instrument.currency(), today).orElseThrow(() -> new PricingException("Missing rate for " + instrument.currency()));
        double q = marketData.dividendYield(instrument.ticker()).orElse(0.0);
        double forward = spot * Math.exp((r - q) * t);
        double value = forward * instrument.quantity();
        return new PriceResult(value, instrument.currency());
    }
}
