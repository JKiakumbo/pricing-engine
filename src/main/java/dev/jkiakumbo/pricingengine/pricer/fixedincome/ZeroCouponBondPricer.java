package dev.jkiakumbo.pricingengine.pricer.fixedincome;

import dev.jkiakumbo.pricingengine.domain.ZeroCouponBond;
import dev.jkiakumbo.pricingengine.marketdata.MarketDataProvider;
import dev.jkiakumbo.pricingengine.pricer.Pricer;
import dev.jkiakumbo.pricingengine.pricer.PricingException;
import dev.jkiakumbo.pricingengine.service.PriceResult;
import dev.jkiakumbo.pricingengine.service.PricingContext;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class ZeroCouponBondPricer implements Pricer<ZeroCouponBond> {
    @Override
    public PriceResult price(ZeroCouponBond instrument, PricingContext context) throws PricingException {
       MarketDataProvider marketData = context.marketData();
       double y = marketData.interestRate(instrument.currency(), context.valuationDate()).orElseThrow(() -> new PricingException("Missing rate"));
        LocalDate today = context.valuationDate();
        double t = Math.max(0.0, ChronoUnit.DAYS.between(today, instrument.maturity())) / 365.0;
        double pv = instrument.face() * Math.exp(-y * t);

        return new PriceResult(pv, instrument.currency());
    }
}
