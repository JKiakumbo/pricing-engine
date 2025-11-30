package dev.jkiakumbo.pricingengine.pricer;

public class PricingException extends RuntimeException {
    public PricingException(String message) {
        super(message);
    }

    public PricingException(String message, Throwable throwable) {
        super(message, throwable);
    }
}
