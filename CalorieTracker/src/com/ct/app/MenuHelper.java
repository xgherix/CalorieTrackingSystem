package com.ct.app;

import java.util.Scanner;

public class MenuHelper {
    private final Scanner sc;

    public MenuHelper(Scanner sc) {
        this.sc = sc;
    }

    public int showMainMenu() {
        System.out.println("\n=== Menu Kryesore ===");
        System.out.println("1) Shto ushqim");
        System.out.println("2) Gjenero raport mujor");
        System.out.println("3) Vendos kufirin ditor");
        System.out.println("0) Dil");
        System.out.print("Zgjedhja: ");
        return Integer.parseInt(sc.nextLine());
    }
}
