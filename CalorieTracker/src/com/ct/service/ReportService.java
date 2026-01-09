package com.ct.service;

import com.ct.domain.FoodEntry;
import com.ct.domain.FoodEntryRepository;

import java.sql.SQLException;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;

public class ReportService {

    private static final double DEFAULT_MONTHLY_EXPENSE_LIMIT = 1000.0;

    private final FoodEntryRepository foodRepo;

    public ReportService(FoodEntryRepository foodRepo) {
        this.foodRepo = foodRepo;
    }

    public MonthlyReport generateMonthlyReport(
            int userId,
            int year,
            int month
    ) {
        try {
            YearMonth ym = YearMonth.of(year, month);
            LocalDate from = ym.atDay(1);
            LocalDate to = ym.atEndOfMonth();

            List<FoodEntry> entries =
                    foodRepo.findByDateRange(userId, from, to);

            int totalCalories = calculateTotalCalories(entries);
            double totalExpenses = calculateTotalExpenses(entries);

            boolean exceeded =
                    totalExpenses > DEFAULT_MONTHLY_EXPENSE_LIMIT;

            return new MonthlyReport(
                    from,
                    to,
                    totalCalories,
                    totalExpenses,
                    exceeded,
                    entries
            );

        } catch (SQLException e) {
            throw new RuntimeException("Error generating monthly report", e);
        }
    }

    // ---------------- Calculations ----------------

    private int calculateTotalCalories(List<FoodEntry> entries) {
        return entries.stream()
                .mapToInt(FoodEntry::getCalories)
                .sum();
    }

    private double calculateTotalExpenses(List<FoodEntry> entries) {
        return entries.stream()
                .mapToDouble(FoodEntry::getPrice)
                .sum();
    }

    // ---------------- Result type ----------------

    public record MonthlyReport(
            LocalDate fromDate,
            LocalDate toDate,
            int totalCalories,
            double totalExpenses,
            boolean expenseLimitExceeded,
            List<FoodEntry> entries
    ) {}
}
