package com.bespalov.taxi.domain;

public class ComfortOrder extends Order {
    private int bonus;

    public ComfortOrder(String destination, int price, double distance, FareType fareType, int bonus) {
        super(destination, price, distance, fareType);
        this.bonus = bonus;
    }


    public int getBonus() {
        return bonus;
    }

    public void setBonus(int bonus) {
        this.bonus = bonus;
    }

    @Override
    public String toString() {
        return "Клиент ехал по адресу " + this.destination +
                " за эту поездку вы зарабоатли " + this.price +
                " руб. и проехали " + this.distance + " км " +
                " а так же получили бонус за кофортную машину в размере " + this.bonus + " руб.";
    }

    @Override
    public int calculateTotalProfit() {
        return price + bonus;
    }

}
