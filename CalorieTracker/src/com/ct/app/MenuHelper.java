package com.ct.app;

import com.ct.domain.FoodEntry;
import com.ct.domain.User;
import com.ct.service.AuthService;
import com.ct.service.FoodService;
import com.ct.service.ReportService;

import java.time.LocalDate;
import java.util.Scanner;

public class MenuHelper {

    private final Scanner sc;
    private final AuthService authService;
    private final FoodService foodService;
    private final ReportService reportService;

    private User currentUser;

    public MenuHelper(
            Scanner sc,
            AuthService authService,
            FoodService foodService,
            ReportService reportService
    ) {
        this.sc = sc;
        this.authService = authService;
        this.foodService = foodService;
        this.reportService = reportService;
    }

    public void start() {
        authenticate();

        boolean running = true;
        while (running) {
            int choice = readMainMenuChoice();
            switch (choice) {
                case 1 -> addFood();
                case 2 -> generateMonthlyReport();
                case 3 -> updateDailyLimit();
                case 0 -> running = false;
                default -> System.out.println("Zgjedhje e pavlefshme.");
            }
        }

        System.out.println("Mirupafshim!");
    }

    // ---------------- UI methods ----------------

    private void authenticate() {
        System.out.println("=== Calorie Tracker ===");
        System.out.println("1) Regjistrohu");
        System.out.println("2) Hyr në sistem");

        int choice = readInt("Zgjedhja: ");

        if (choice == 1) {
            System.out.print("Username: ");
            String username = sc.nextLine();

            System.out.print("Email: ");
            String email = sc.nextLine();

            System.out.print("Password: ");
            String password = sc.nextLine();

            authService.register(username, email, password);
            currentUser = authService.login(username, password);
        } else if (choice == 2) {
            System.out.print("Username: ");
            String username = sc.nextLine();

            System.out.print("Password: ");
            String password = sc.nextLine();

            currentUser = authService.login(username, password);
            if (currentUser == null) {
                throw new IllegalStateException("Login dështoi.");
            }
        } else {
            throw new IllegalStateException("Zgjedhje e pavlefshme.");
        }
    }

    private int readMainMenuChoice() {
        System.out.println("\n=== Menu Kryesore ===");
        System.out.println("1) Shto ushqim");
        System.out.println("2) Gjenero raport mujor");
        System.out.println("3) Vendos kufirin ditor");
        System.out.println("0) Dil");
        return readInt("Zgjedhja: ");
    }

    private void addFood() {

        System.out.print("Produkt: ");
        String productName = sc.nextLine();

        int calories = readInt("Kalori: ");
        double price = readDouble("Çmim (€): ");

        FoodEntry entry = new FoodEntry(
                currentUser.getUserId(),
                LocalDate.now(),
                productName,
                calories,
                price
        );

        foodService.addFoodEntry(entry);
        System.out.println("Ushqimi u shtua.");
    }


    private void generateMonthlyReport() {
        int year = readInt("Viti: ");
        int month = readInt("Muaji: ");

        var r = reportService.generateMonthlyReport(
                currentUser.getUserId(), year, month
        );

        System.out.println("Kalori totale: " + r.totalCalories());
        System.out.println("Shpenzime totale: " + r.totalExpenses());
    }

    private void updateDailyLimit() {
        int limit = readInt("Kufiri i ri ditor (kcal): ");
        authService.updateDailyLimit(currentUser.getUserId(), limit);
        
        System.out.println("Kufiri u përditësua.");
    }

    // ---------------- Helper methods ----------------

    private int readInt(String label) {
        while (true) {
            try {
                System.out.print(label);
                return Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Ju lutem shkruani një numër të vlefshëm.");
            }
        }
    }

    private double readDouble(String label) {
        while (true) {
            try {
                System.out.print(label);
                return Double.parseDouble(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Ju lutem shkruani një numër të vlefshëm.");
            }
        }
    }
}
