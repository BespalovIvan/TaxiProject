package com.bespalov.taxi.dto;

import java.time.LocalDateTime;

public class ShiftReportDto {
    private String firstName;
    private String lastName;
    private LocalDateTime shiftDate;
    private int ordersCount;
    private int totalRevenue;

    public ShiftReportDto(String firstName, String lastName, LocalDateTime shiftDate, int ordersCount, int totalRevenue) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.shiftDate = shiftDate;
        this.ordersCount = ordersCount;
        this.totalRevenue = totalRevenue;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public LocalDateTime getShiftDate() {
        return shiftDate;
    }

    public void setShiftDate(LocalDateTime shiftDate) {
        this.shiftDate = shiftDate;
    }

    public int getOrdersCount() {
        return ordersCount;
    }

    public void setOrdersCount(int ordersCount) {
        this.ordersCount = ordersCount;
    }

    public int getTotalRevenue() {
        return totalRevenue;
    }

    public void setTotalRevenue(int totalRevenue) {
        this.totalRevenue = totalRevenue;
    }

    @Override
    public String toString() {
        return "ShiftReportDto{" +
                "firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", shiftDate=" + shiftDate +
                ", ordersCount=" + ordersCount +
                ", totalRevenue=" + totalRevenue +
                '}';
    }
}
