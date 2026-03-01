package com.bespalov.taxi.service;

import com.bespalov.taxi.domain.Order;

import java.util.List;

public interface TaxiService {
    void startShift();

    void stopShift(List<Order> orders, int driverId);

    void processOrders(int currentDriverId);

    Order createOrder(String fareName);

    void showHistory(int driverId);
}
