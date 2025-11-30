package dev.jkiakumbo.pricingengine.marketdata;

import java.time.LocalDate;
import java.util.Locale;
import java.util.Optional;

public interface MarketDataProvider {
    Optional<Double> fxSpot(String base, String quote);
    Optional<Double> interestRate(String currency, LocalDate asOf);
    Optional<Double> dividendYield(String ticker);
    Optional<Double> spotPrice(String symbol);
    Optional<Double> volatility(String symbol, double tenorYears);
}
