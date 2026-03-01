package com.bespalov.taxi.service.impl;

import com.bespalov.taxi.domain.Driver;
import com.bespalov.taxi.exceptions.AuthException;
import com.bespalov.taxi.repository.ReportRepository;
import com.bespalov.taxi.service.AuthService;
import com.bespalov.taxi.util.ConsoleHelper;

public class AuthServiceImpl implements AuthService {
    private final ReportRepository dbReportRepository;
    private final ConsoleHelper consoleHelper = new ConsoleHelper();

    public AuthServiceImpl(ReportRepository dbReportRepository) {
        this.dbReportRepository = dbReportRepository;
    }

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

    public int login() {
        Driver currentDriver = dbReportRepository.getDriverById(consoleHelper.readInt("Введите ваш ID для начала смены"))
                .orElseThrow(() -> new AuthException("""
                        Водитель не найден!
                        Смена не возможна, для продолжения работы зарегестрируйтесь."""));
        System.out.println("Смена начата, водитель " + currentDriver.getFirstName());
        return currentDriver.getId();
    }

    public void registration() {
        String firstName = consoleHelper.readString("Введите ваше имя");
        String lastName = consoleHelper.readString("Введите вашу фамилию");
        Driver newDriver = new Driver(firstName, lastName);
        int driverId = dbReportRepository.saveDriver(newDriver);
        System.out.println("Водитель " + newDriver.getFirstName() + " " + newDriver.getLastName() +
                " Успешно зарегестрирован, ваш ID для автоизации " + driverId);
    }
}
