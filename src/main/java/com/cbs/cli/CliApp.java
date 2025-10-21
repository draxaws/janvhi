package com.cbs.cli;

import com.cbs.config.AppConfig;
import com.cbs.db.DatabaseBootstrap;
import com.cbs.service.AuthService;
import com.cbs.service.CycleService;
import com.cbs.service.HistoryService;
import com.cbs.service.StudentService;

import java.util.Scanner;

public class CliApp {
    private final Scanner scanner = new Scanner(System.in);

    public void start() {
        AppConfig.load();
        DatabaseBootstrap.initialize();

        AuthService authService = new AuthService();
        StudentService studentService = new StudentService();
        CycleService cycleService = new CycleService();
        HistoryService historyService = new HistoryService();

        System.out.println("=== Cycle Borrowing System (CBS) ===");
        String currentStudentId = null;
        while (true) {
            if (currentStudentId == null) {
                System.out.println("1) Register  2) Login  0) Exit");
                String choice = scanner.nextLine().trim();
                switch (choice) {
                    case "1":
                        currentStudentId = Screens.register(scanner, authService);
                        break;
                    case "2":
                        currentStudentId = Screens.login(scanner, authService);
                        break;
                    case "0":
                        System.out.println("Goodbye!");
                        return;
                    default:
                        System.out.println("Invalid choice");
                }
            } else {
                System.out.println("Logged in as: " + currentStudentId);
                System.out.println("1) Profile  2) My Cycles  3) Browse & Borrow  4) Return  5) History  6) Search  9) Logout  0) Exit");
                String choice = scanner.nextLine().trim();
                switch (choice) {
                    case "1":
                        Screens.profile(scanner, currentStudentId, studentService);
                        break;
                    case "2":
                        Screens.myCycles(scanner, currentStudentId, cycleService);
                        break;
                    case "3":
                        Screens.browseAndBorrow(scanner, currentStudentId, cycleService);
                        break;
                    case "4":
                        Screens.returnCycle(scanner, currentStudentId, cycleService);
                        break;
                    case "5":
                        Screens.history(scanner, currentStudentId, historyService);
                        break;
                    case "6":
                        Screens.search(scanner, currentStudentId, cycleService);
                        break;
                    case "9":
                        currentStudentId = null;
                        break;
                    case "0":
                        System.out.println("Goodbye!");
                        return;
                    default:
                        System.out.println("Invalid choice");
                }
            }
        }
    }
}
