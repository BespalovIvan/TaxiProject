package com.bespalov.taxi.factory;

import com.bespalov.taxi.domain.FareType;
import com.bespalov.taxi.domain.ComfortOrder;
import com.bespalov.taxi.domain.EconomyOrder;
import com.bespalov.taxi.domain.Order;
import com.bespalov.taxi.util.ConsoleHelper;

public class OrderFactory {
    private static final ConsoleHelper CONSOLE_HELPER = new ConsoleHelper();

    public static Order createOrder(FareType type) {
        String destination = CONSOLE_HELPER.readString("Введите пункт назначения");
        int price = CONSOLE_HELPER.readInt("Введите стоимость");
        double distance = CONSOLE_HELPER.readDouble("Введите расстояние");
        switch (type) {
            case ECONOMY: {
                return new EconomyOrder(destination, price, distance, FareType.ECONOMY);
            }
            case COMFORT: {
                int bonus = CONSOLE_HELPER.readInt("Введите стоимость бонуса за комфорт");
                return new ComfortOrder(destination, price, distance, FareType.COMFORT, bonus);
            }
            default:
                return null;
        }
    }
}