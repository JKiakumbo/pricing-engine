package dev.jkiakumbo.pricingengine.marketdata;

import java.time.LocalDate;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryMarketDataProvider implements MarketDataProvider {
    private final Map<String, Double> spots = new ConcurrentHashMap<>();
    private final Map<String, Double> rates = new ConcurrentHashMap<>();
    private final Map<String, Double> vols = new ConcurrentHashMap<>();
    private final Map<String, Double> dividends = new ConcurrentHashMap<>();

    public void putSpot(String key, double value) {
        spots.put(key, value);
    }

    public void putRate(String key, double value) {
        rates.put(key, value);
    }

    public void putVol(String symbolTenor, double vol) {
        vols.put(symbolTenor, vol);
    }

    public void putDividend(String symbol, double yield) {
        dividends.put(symbol, yield);
    }


    @Override
    public Optional<Double> fxSpot(String base, String quote) {
        return Optional.ofNullable(spots.get(base + "/" + quote));
    }

    @Override
    public Optional<Double> interestRate(String currency, LocalDate asOf) {
        return Optional.ofNullable(rates.get(currency));
    }

    @Override
    public Optional<Double> dividendYield(String ticker) {
        return Optional.ofNullable(dividends.get(ticker));
    }

    @Override
    public Optional<Double> spotPrice(String symbol) {
        return Optional.ofNullable(spots.get(symbol));
    }

    @Override
    public Optional<Double> volatility(String symbol, double tenorYears) {
        return Optional.ofNullable(vols.get(symbol + ":" + tenorYears + "Y"));
    }
}
