package com.bespalov.taxi;

import com.bespalov.taxi.exceptions.TaxiException;
import com.bespalov.taxi.service.TaxiService;

public class TaxiApp {
    private static final TaxiService TAXI_SERVICE = new TaxiService();

    public static void main(String[] args) {
        try {
            TAXI_SERVICE.startShift();
        } catch (TaxiException e) {
            System.out.println(e.getMessage());
        }
    }
}


