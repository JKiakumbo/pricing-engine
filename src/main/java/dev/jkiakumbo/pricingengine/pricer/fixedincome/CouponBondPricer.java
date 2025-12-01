package dev.jkiakumbo.pricingengine.pricer.fixedincome;

import dev.jkiakumbo.pricingengine.domain.CouponBond;
import dev.jkiakumbo.pricingengine.marketdata.MarketDataProvider;
import dev.jkiakumbo.pricingengine.pricer.Pricer;
import dev.jkiakumbo.pricingengine.pricer.PricingException;
import dev.jkiakumbo.pricingengine.service.PriceResult;
import dev.jkiakumbo.pricingengine.service.PricingContext;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class CouponBondPricer implements Pricer<CouponBond> {
    @Override
    public PriceResult price(CouponBond instrument, PricingContext context) throws PricingException {
        MarketDataProvider marketData = context.marketData();
        double y = marketData.interestRate(instrument.currency(), context.valuationDate()).orElseThrow(() -> new PricingException("Missing rate"));
        LocalDate today = context.valuationDate();
        double years = Math.max(0.0, ChronoUnit.DAYS.between(today, instrument.maturity())) / 365.0;
        int periods = (int)Math.round(years * instrument.couponsPerYer());
        double coupon = instrument.coupon() * instrument.face() / instrument.couponsPerYer();
        double pvCoupon = 0.0;
        for (int i = 1; i <= periods ; i++) {
            double t = i / (double) instrument.couponsPerYer();
            pvCoupon += coupon / Math.pow(1.0 + y / instrument.couponsPerYer(), i);
        }
        double pvPrincipal = instrument.face() / Math.pow(1.0 + y / instrument.couponsPerYer(), periods);
        return new PriceResult(pvCoupon + pvPrincipal, instrument.currency());
    }
}
