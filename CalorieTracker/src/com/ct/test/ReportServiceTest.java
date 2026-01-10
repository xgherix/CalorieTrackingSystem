package com.ct.test;

import com.ct.domain.FoodEntry;
import com.ct.domain.FoodEntryRepository;
import com.ct.service.ReportService;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class ReportServiceTest {

    @Test
    void generateMonthlyReport_shouldCalculateTotalsCorrectly() {

        // given
        FoodEntryRepository foodRepo = new FoodEntryRepository();
        ReportService reportService = new ReportService(foodRepo);

        FoodEntry entry = new FoodEntry(
                0,
                LocalDate.of(2025, 12, 1),
                "Burger",
                500,
                5.0
        );
        entry.setUserId(1);

        foodRepo.save(entry);

        // when
        var report = reportService.generateMonthlyReport(1, 2025, 12);

        // then
        assertNotNull(report);
        assertEquals(500, report.totalCalories);
        assertEquals(5.0, report.totalExpenses);
    }
}