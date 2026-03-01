package com.bespalov.taxi.domain;

public abstract class Order {

    protected String destination;
    protected int price;
    protected double distance;
    protected FareType fareType;


    public Order(String destination, int price, double distance, FareType fareType) {
        this.destination = destination;
        this.price = price;
        this.distance = distance;
        this.fareType = fareType;
    }

    public abstract int calculateTotalProfit();

    public FareType getFareType() {
        return fareType;
    }

    public void setFareType(FareType fareType) {
        this.fareType = fareType;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public double getDistance() {
        return distance;
    }

    public void setDistance(double distance) {
        this.distance = distance;
    }


    @Override
    public String toString() {
        return "Клиент ехал по адресу " + destination +
                " за эту поездку вы зарабоатли " + price +
                " руб. и проехали " + distance + " км";
    }


}
