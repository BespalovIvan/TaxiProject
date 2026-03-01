package com.bespalov.taxi.util;

import com.bespalov.taxi.dto.ShiftReportDto;

import java.time.format.DateTimeFormatter;
import java.util.List;

public class ReportView {
    public void print(List<ShiftReportDto> reports) {
        if (reports.isEmpty()) {
            System.out.println("У вас еще нет завершенных смен!");
        } else {
            System.out.println("--- История прошлых смен ---");
            for (ShiftReportDto report : reports) {
                System.out.printf("Водитель: %s %s | Дата: %s | Заказов: %d | Выручка: %d руб.%n",
                        report.getFirstName(),
                        report.getLastName(),
                        report.getShiftDate().format(DateTimeFormatter.ofPattern("dd-MM-yyyy")),
                        report.getOrdersCount(),
                        report.getTotalRevenue());
                System.out.println("-------------------------");
            }
        }

    }
}
