package com.bespalov.taxi.dto;

import com.bespalov.taxi.domain.Order;

import java.util.List;

public class ShiftSummaryDto {
    private List<Order> orders;
    private int driverId;

    public ShiftSummaryDto(List<Order> orders, int driverId) {
        this.orders = orders;
        this.driverId = driverId;
    }

    public List<Order> getOrders() {
        return orders;
    }

    public void setOrders(List<Order> orders) {
        this.orders = orders;
    }

    public int getDriverId() {
        return driverId;
    }

    public void setDriverId(int driverId) {
        this.driverId = driverId;
    }
}
