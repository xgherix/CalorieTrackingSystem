package com.ct.servicetest;

import com.ct.domain.FoodEntry;
import com.ct.repository.FoodEntryRepository;
import com.ct.service.ReportService;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.*;

public class ReportServiceTest {

    @Test
    void testGenerateMonthlyReport() throws Exception {
        FoodEntryRepository foodRepo = new FoodEntryRepository();
        ReportService reportService = new ReportService(foodRepo);

        FoodEntry e = new FoodEntry();
        e.setUserId(1);
        e.setDate(LocalDate.of(2025, 12, 1));
        e.setProductName("Burger");
        e.setCalories(500);
        e.setPrice(5.0);
        foodRepo.save(e); // sigurohu që ke metodën save() në FoodEntryRepository

        var report = reportService.generateMonthlyReport(1, 2025, 12);
        assertEquals(500, report.totalCalories);
        assertEquals(5.0, report.totalExpenses);
    }
}
