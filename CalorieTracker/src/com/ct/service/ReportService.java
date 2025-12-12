package com.ct.service;

import com.ct.domain.FoodEntry;
import com.ct.repository.FoodEntryRepository;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;

public class ReportService {
    private final FoodEntryRepository foodRepo;

    public static class MonthlyReport {
        public int totalCalories;
        public double totalExpenses;
        public boolean expensesExceeded;
        public List<FoodEntry> entries;
    }

    public ReportService(FoodEntryRepository foodRepo) {
        this.foodRepo = foodRepo;
    }

    public MonthlyReport generateMonthlyReport(int userId, int year, int month) throws Exception {
        YearMonth ym = YearMonth.of(year, month);
        LocalDate from = ym.atDay(1);
        LocalDate to = ym.atEndOfMonth();
        List<FoodEntry> entries = foodRepo.findByDateRange(userId, from, to);

        MonthlyReport r = new MonthlyReport();
        r.entries = entries;
        r.totalCalories = entries.stream().mapToInt(FoodEntry::getCalories).sum();
        r.totalExpenses = entries.stream().map(e -> e.getPrice() == null ? 0.0 : e.getPrice()).mapToDouble(Double::doubleValue).sum();
        r.expensesExceeded = r.totalExpenses > 1000.0;
        return r;
    }
}
