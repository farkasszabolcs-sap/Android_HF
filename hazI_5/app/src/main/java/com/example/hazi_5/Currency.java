package com.example.hazi_5;

import java.util.ArrayList;
import java.util.List;

public class Currency {
    public final String fullName;
    public final String shortName;
    public final String buyRate;
    public final String sellRate;
    public boolean isExpanded = false;

    public int textColor=0xFF000000;

    public Currency( String fullName, String shortName, String buyRate, String sellRate) {
        this.fullName = fullName;
        this.shortName = shortName;
        this.buyRate = buyRate;
        this.sellRate = sellRate;
    }

    public static List<Currency> getCurrencies(){
        List<Currency> currencies=new ArrayList<>();

        currencies.add(new Currency( "Euro", "EUR", "4,4100 RON", "4,5500 RON"));
        currencies.add(new Currency( "Dolar american", "USD", "3,9750 RON", "4,1450 RON"));
        currencies.add(new Currency( "Lira sterlina", "GBP", "6,1250 RON", "6,3550 RON"));

        return currencies;
    }
}
