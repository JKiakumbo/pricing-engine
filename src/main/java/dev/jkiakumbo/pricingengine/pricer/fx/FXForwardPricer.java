package dev.jkiakumbo.pricingengine.pricer.fx;

import dev.jkiakumbo.pricingengine.domain.FXPair;
import dev.jkiakumbo.pricingengine.marketdata.MarketDataProvider;
import dev.jkiakumbo.pricingengine.pricer.Pricer;
import dev.jkiakumbo.pricingengine.pricer.PricingException;
import dev.jkiakumbo.pricingengine.service.PriceResult;
import dev.jkiakumbo.pricingengine.service.PricingContext;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class FXForwardPricer implements Pricer<FXPair> {

    @Override
    public PriceResult price(FXPair instrument, PricingContext context) throws PricingException {
        MarketDataProvider marketDate = context.marketData();
        double spot = marketDate.fxSpot(instrument.baseCurrency(), instrument.quoteCurrency())
                .orElseThrow(() -> new PricingException("Missing Spot"));
        LocalDate today = context.valuationDate();
        double t = Math.max(0.0, ChronoUnit.DAYS.between(today, instrument.maturity())) / 365.0;
        double rQuote = marketDate.interestRate(instrument.quoteCurrency(), today).orElseThrow(() -> new PricingException("Missing rate for " + instrument.quoteCurrency()));
        double rBase = marketDate.interestRate(instrument.baseCurrency(), today).orElseThrow(() -> new PricingException("Missing rate for " + instrument.baseCurrency()));
        double forward = spot * Math.exp((rQuote - rBase) * t);
        double value = forward * instrument.notional();
        return new PriceResult(value, instrument.quoteCurrency());
    }

}
