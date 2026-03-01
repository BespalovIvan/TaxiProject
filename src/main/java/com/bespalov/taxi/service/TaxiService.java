package com.bespalov.taxi.service;

import com.bespalov.taxi.domain.FareType;
import com.bespalov.taxi.domain.Order;
import com.bespalov.taxi.dto.ShiftReportDto;
import com.bespalov.taxi.dto.ShiftSummaryDto;
import com.bespalov.taxi.exceptions.OrderException;
import com.bespalov.taxi.factory.OrderFactory;
import com.bespalov.taxi.repository.DbReportRepository;
import com.bespalov.taxi.repository.ReportRepository;
import com.bespalov.taxi.util.ConsoleHelper;
import com.bespalov.taxi.util.ReportView;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;

public class TaxiService {
    private final ReportRepository dbReportRepository = new DbReportRepository();
    private final AuthService authService = new AuthService();
    private final ReportView reportView = new ReportView();
    private final ConsoleHelper consoleHelper = new ConsoleHelper();

    public TaxiService() {
    }

    public void startShift() {
        int currentDriverId;
        try {
            currentDriverId = authService.authorizeDriver();
            processOrders(currentDriverId);

        } catch (InputMismatchException e) {
            System.out.println("Вы ввели неверное значение!");
        }
    }

    private void stopShift(List<Order> orders, int driverId) {
        ShiftSummaryDto shiftSummaryDto = new ShiftSummaryDto(orders, driverId);
        dbReportRepository.saveHistory(shiftSummaryDto);
        System.out.println("Отчет о прошедшей смене успешно сохранен! Спасибо за работу! Всего доброго!");
    }

    private void processOrders(int currentDriverId) {
        List<Order> orders = new ArrayList<>();
        while (true) {
            try {
                String input = consoleHelper.readString("""
                        Введите ваш тариф Эконом/Комфорт или Стоп для завершения.
                        Для просмотра отчета за предыдущие смены введите Отчет""").toLowerCase().trim();
                switch (input) {
                    case "стоп" -> {
                        stopShift(orders, currentDriverId);
                        return;
                    }
                    case "эконом", "комфорт" -> orders.add(createOrder(input));
                    case "отчет" -> showHistory(currentDriverId);
                    default -> System.out.println("Неизвестная команда!");
                }
            } catch (OrderException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private Order createOrder(String fareName) {
        return FareType.findByName(fareName)
                .map(OrderFactory::createOrder).orElseThrow(() -> new OrderException("Тариф не найден" + fareName));
    }

    private void showHistory(int driverId) {
        List<ShiftReportDto> historyOrders = dbReportRepository.getHistoryOrdersByDriverId(driverId);
        reportView.print(historyOrders);
    }
}
