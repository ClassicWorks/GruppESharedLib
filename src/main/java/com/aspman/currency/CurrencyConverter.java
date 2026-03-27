package com.aspman.currency;

import java.util.HashMap;
import java.util.Map;

public class CurrencyConverter {

    private static final Map<Currency, Double> RATES_FROM_SEK = new HashMap<>();

    static {
        RATES_FROM_SEK.put(Currency.SEK, 1.0);
        RATES_FROM_SEK.put(Currency.JPY, 17.0);
        RATES_FROM_SEK.put(Currency.PLN, 0.39);
        RATES_FROM_SEK.put(Currency.USD, 0.109);
        RATES_FROM_SEK.put(Currency.EUR, 0.092);
        RATES_FROM_SEK.put(Currency.GBP, 0.080);
    }

    public static double convert(double amountInSek, Currency targetCurrency) {
        Double rate = RATES_FROM_SEK.get(targetCurrency);
        if (rate == null) {
            throw new IllegalArgumentException("No exchange rate found for currency: " + targetCurrency);
        }
        return amountInSek * rate;
    }
}
