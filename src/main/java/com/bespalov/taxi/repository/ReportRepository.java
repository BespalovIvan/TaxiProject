package com.bespalov.taxi.repository;

import com.bespalov.taxi.domain.Driver;
import com.bespalov.taxi.dto.ShiftReportDto;
import com.bespalov.taxi.dto.ShiftSummaryDto;

import java.util.List;
import java.util.Optional;

public interface ReportRepository {
    List<ShiftReportDto> getHistoryOrdersByDriverId(int driverId);

    void saveHistory(ShiftSummaryDto shiftSummaryDto);

    Optional<Driver> getDriverById(int id);

    int saveDriver(Driver driver);

}
