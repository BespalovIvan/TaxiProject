package com.bespalov.taxi.service;

import com.bespalov.taxi.domain.Driver;
import com.bespalov.taxi.exceptions.AuthException;
import com.bespalov.taxi.repository.DbReportRepository;
import com.bespalov.taxi.repository.ReportRepository;
import com.bespalov.taxi.util.ConsoleHelper;

public class AuthService {
    private final ReportRepository dbReportRepository = new DbReportRepository();
    private final ConsoleHelper consoleHelper = new ConsoleHelper();

    public int authorizeDriver() {
        while (true) {
            try {
                String inputMessage = consoleHelper.readString("""
                        Добро пожаловать! Чтобы начать смену введите Вход!
                        Если вы новый водитель введите Регистрация!""").toLowerCase().trim();
                switch (inputMessage) {
                    case "вход" -> {
                        return login();
                    }
                    case "регистрация" -> registration();
                    default -> throw new AuthException("Неизвестная команда!");
                }

            } catch (AuthException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private int login() {
        Driver currentDriver = dbReportRepository.getDriverById(consoleHelper.readInt("Введите ваш ID для начала смены"))
                .orElseThrow(() -> new AuthException("""
                        Водитель не найден!
                        Смена не возможна, для продолжения работы зарегестрируйтесь."""));
        System.out.println("Смена начата, водитель " + currentDriver.getFirstName());
        return currentDriver.getId();
    }

    private void registration() {
        String firstName = consoleHelper.readString("Введите ваше имя");
        String lastName = consoleHelper.readString("Введите вашу фамилию");
        Driver newDriver = new Driver(firstName, lastName);
        int driverId = dbReportRepository.saveDriver(newDriver);
        System.out.println("Водитель " + newDriver.getFirstName() + " " + newDriver.getLastName() +
                " Успешно зарегестрирован, ваш ID для автоизации " + driverId);
    }
}
