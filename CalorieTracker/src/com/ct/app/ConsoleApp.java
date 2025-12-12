package com.ct.app;

import com.ct.domain.FoodEntry;
import com.ct.domain.User;
import com.ct.repository.FoodEntryRepository;
import com.ct.repository.UserRepository;
import com.ct.service.AuthService;
import com.ct.service.FoodService;
import com.ct.service.ReportService;

import java.time.LocalDate;
import java.util.Scanner;

public class ConsoleApp {
    public static void main(String[] args) throws Exception {
        // Inicializimi i repository-ve dhe shërbimeve
        UserRepository userRepo = new UserRepository();
        FoodEntryRepository foodRepo = new FoodEntryRepository();
        AuthService authService = new AuthService(userRepo);
        FoodService foodService = new FoodService(foodRepo, userRepo);
        ReportService reportService = new ReportService(foodRepo);

        // try-with-resources → Scanner mbyllet automatikisht kur del nga blloku
        try (Scanner sc = new Scanner(System.in)) {
            User currentUser = null;

            System.out.println("=== Calorie Tracker ===");
            System.out.println("1) Regjistrohu");
            System.out.println("2) Hyr në sistem");
            System.out.print("Zgjedhja: ");
            int choice = Integer.parseInt(sc.nextLine());

            if (choice == 1) {
                User u = new User();
                System.out.print("Username: ");
                u.setUsername(sc.nextLine());
                System.out.print("Email: ");
                u.setEmail(sc.nextLine());
                u.setDailyCalorieLimit(2500);
                System.out.print("Password: ");
                String p = sc.nextLine();
                authService.register(u, p);
                System.out.println("Regjistrimi u krye me sukses!");
                currentUser = authService.login(u.getUsername(), p);
            } else if (choice == 2) {
                System.out.print("Username: ");
                String un = sc.nextLine();
                System.out.print("Password: ");
                String pw = sc.nextLine();
                currentUser = authService.login(un, pw);
                if (currentUser == null) {
                    System.out.println("Kredencialet janë të pasakta!");
                    return;
                }
            } else {
                System.out.println("Dalje...");
                return;
            }

            // Menu kryesore
            while (true) {
                System.out.println("\n=== Menu Kryesore ===");
                System.out.println("1) Shto ushqim");
                System.out.println("2) Gjenero raport mujor");
                System.out.println("3) Vendos kufirin ditor");
                System.out.println("0) Dil");
                System.out.print("Zgjedhja: ");
                int ch = Integer.parseInt(sc.nextLine());

                if (ch == 0) break;

                switch (ch) {
                    case 1 -> {
                        FoodEntry e = new FoodEntry();
                        e.setUserId(currentUser.getUserId());
                        e.setDate(LocalDate.now());
                        System.out.print("Produkt: ");
                        e.setProductName(sc.nextLine());
                        System.out.print("Kalori: ");
                        e.setCalories(Integer.parseInt(sc.nextLine()));
                        System.out.print("Çmim (€): ");
                        e.setPrice(Double.parseDouble(sc.nextLine()));
                        boolean exceeded = foodService.addFoodEntry(e);
                        System.out.println("U shtua ushqimi. " + (exceeded ? "KUJDES: Kufiri ditor u tejkalua!" : ""));
                    }
                    case 2 -> {
                        System.out.print("Viti: ");
                        int y = Integer.parseInt(sc.nextLine());
                        System.out.print("Muaji: ");
                        int m = Integer.parseInt(sc.nextLine());
                        var r = reportService.generateMonthlyReport(currentUser.getUserId(), y, m);
                        System.out.printf("Kalori totale: %d%n", r.totalCalories);
                        System.out.printf("Shpenzime totale: %.2f€%n", r.totalExpenses);
                        System.out.println(r.expensesExceeded ? "KUJDES: Shpenzimet > 1000€" : "Shpenzimet brenda kufirit.");
                    }
                    case 3 -> {
                        System.out.print("Kufiri i ri ditor (kcal): ");
                        int limit = Integer.parseInt(sc.nextLine());
                        currentUser.setDailyCalorieLimit(limit);
                        userRepo.updateDailyLimit(currentUser.getUserId(), limit);
                        System.out.println("Kufiri u përditësua.");
                    }
                    default -> System.out.println("Zgjedhje e pavlefshme.");
                }
            }

            System.out.println("Mirupafshim!");
        } // Scanner mbyllet automatikisht këtu
    }
}
