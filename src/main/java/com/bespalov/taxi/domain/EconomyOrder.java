package com.bespalov.taxi.domain;

public class EconomyOrder extends Order {

    public EconomyOrder(String destination, int price, double distance, FareType fareType) {
        super(destination, price, distance, fareType);
    }

    @Override
    public int calculateTotalProfit() {
        return price;
    }
}
