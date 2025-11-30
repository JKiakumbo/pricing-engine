package dev.jkiakumbo.pricingengine.cache;

import dev.jkiakumbo.pricingengine.service.PriceResult;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class ValuationCache {
    private final Map<String, PriceResult> cache = new ConcurrentHashMap<>();

    public PriceResult get(String key) {
        return cache.get(key);
    }

    public void put(String key, PriceResult value) {
        cache.put(key, value);
    }

    public void invalidate(String key) {
        cache.remove(key);
    }

    public void clear() {
        cache.clear();
    }
}
