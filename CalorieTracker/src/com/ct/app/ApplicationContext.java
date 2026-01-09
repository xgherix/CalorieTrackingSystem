package com.ct.app;

import com.ct.domain.FoodEntryRepository;
import com.ct.domain.UserRepository;
import com.ct.service.AuthService;
import com.ct.service.FoodService;
import com.ct.service.ReportService;

import java.util.Scanner;

public class ApplicationContext {

    private final Scanner scanner;
    private final UserRepository userRepository;
    private final FoodEntryRepository foodEntryRepository;

    private final AuthService authService;
    private final FoodService foodService;
    private final ReportService reportService;

    private final MenuHelper menuHelper;

    public ApplicationContext() {
        this.scanner = new Scanner(System.in);

        this.userRepository = new UserRepository();
        this.foodEntryRepository = new FoodEntryRepository();

        this.authService = new AuthService(userRepository);
        this.foodService = new FoodService(foodEntryRepository, userRepository);
        this.reportService = new ReportService(foodEntryRepository);

        this.menuHelper = new MenuHelper(
                scanner,
                authService,
                foodService,
                reportService
        );
    }

    public MenuHelper getMenuHelper() {
        return menuHelper;
    }
}
