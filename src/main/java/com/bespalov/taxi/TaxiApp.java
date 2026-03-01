package com.bespalov.taxi;

import com.bespalov.taxi.config.ConnectDb;
import com.bespalov.taxi.exceptions.TaxiException;
import com.bespalov.taxi.repository.DbReportRepository;
import com.bespalov.taxi.repository.ReportRepository;
import com.bespalov.taxi.service.AuthService;
import com.bespalov.taxi.service.TaxiService;
import com.bespalov.taxi.service.impl.AuthServiceImpl;
import com.bespalov.taxi.service.impl.TaxiServiceImpl;

public class TaxiApp {
    public static void main(String[] args) {
        ConnectDb connectDb = new ConnectDb();
        ReportRepository repository = new DbReportRepository(connectDb);
        AuthService authService = new AuthServiceImpl(repository);
        TaxiService taxiService = new TaxiServiceImpl(repository, authService);
        try {
            taxiService.startShift();
        } catch (TaxiException e) {
            System.out.println(e.getMessage());
        }
    }
}


