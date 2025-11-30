package dev.jkiakumbo.pricingengine.service;

import dev.jkiakumbo.pricingengine.marketdata.MarketDataProvider;

import java.time.LocalDate;

public class PricingContext {
    private final MarketDataProvider marketData;
    private final LocalDate valuationDate;

    public PricingContext(MarketDataProvider marketData, LocalDate valuationDate) {
        this.marketData = marketData;
        this.valuationDate = valuationDate;
    }

    public MarketDataProvider marketData() {
        return marketData;
    }

    public LocalDate valuationDate(){
        return valuationDate;
    }
}
