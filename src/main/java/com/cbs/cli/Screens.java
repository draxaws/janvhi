package com.cbs.cli;

import com.cbs.model.Cycle;
import com.cbs.model.Student;
import com.cbs.service.AuthService;
import com.cbs.service.CycleService;
import com.cbs.service.HistoryService;
import com.cbs.service.StudentService;

import java.util.List;
import java.util.Scanner;

public class Screens {
    public static String register(Scanner scanner, AuthService authService) {
        System.out.print("Name: ");
        String name = scanner.nextLine().trim();
        System.out.print("Email: ");
        String email = scanner.nextLine().trim();
        System.out.print("Phone: ");
        String phone = scanner.nextLine().trim();
        System.out.print("Password: ");
        String password = scanner.nextLine();
        try {
            return authService.register(name, email, phone, password);
        } catch (Exception e) {
            System.out.println("Registration failed: " + e.getMessage());
            return null;
        }
    }

    public static String login(Scanner scanner, AuthService authService) {
        System.out.print("Email: ");
        String email = scanner.nextLine().trim();
        System.out.print("Password: ");
        String password = scanner.nextLine();
        try {
            return authService.login(email, password);
        } catch (Exception e) {
            System.out.println("Login failed: " + e.getMessage());
            return null;
        }
    }

    public static void profile(Scanner scanner, String studentId, StudentService studentService) {
        Student student = studentService.getById(studentId);
        if (student == null) {
            System.out.println("Student not found");
            return;
        }
        System.out.println("ID: " + student.getId());
        System.out.println("Name: " + student.getName());
        System.out.println("Email: " + student.getEmail());
        System.out.println("Phone: " + student.getPhone());

        System.out.println("1) Update name 2) Update phone 0) Back");
        String choice = scanner.nextLine().trim();
        switch (choice) {
            case "1":
                System.out.print("New name: ");
                String name = scanner.nextLine();
                studentService.updateName(studentId, name);
                break;
            case "2":
                System.out.print("New phone: ");
                String phone = scanner.nextLine();
                studentService.updatePhone(studentId, phone);
                break;
            default:
                break;
        }
    }

    public static void myCycles(Scanner scanner, String studentId, CycleService cycleService) {
        List<Cycle> mine = cycleService.getCyclesByOwner(studentId);
        if (mine.isEmpty()) {
            System.out.println("No cycles yet.");
        } else {
            mine.forEach(c -> System.out.println(c.getId() + " | " + c.getModel() + " | at " + c.getLocation() + " | available=" + c.isAvailable()));
        }
        System.out.println("1) Add 2) Update 3) Remove 0) Back");
        String choice = scanner.nextLine().trim();
        switch (choice) {
            case "1":
                System.out.print("Model: ");
                String model = scanner.nextLine();
                System.out.print("Description: ");
                String desc = scanner.nextLine();
                System.out.print("Location: ");
                String loc = scanner.nextLine();
                cycleService.addCycle(studentId, model, desc, loc);
                break;
            case "2":
                System.out.print("Cycle ID: ");
                String id = scanner.nextLine();
                System.out.print("New description: ");
                String nd = scanner.nextLine();
                System.out.print("New location: ");
                String nl = scanner.nextLine();
                cycleService.updateCycle(studentId, id, nd, nl);
                break;
            case "3":
                System.out.print("Cycle ID: ");
                String rid = scanner.nextLine();
                cycleService.removeCycle(studentId, rid);
                break;
            default:
                break;
        }
    }

    public static void browseAndBorrow(Scanner scanner, String studentId, CycleService cycleService) {
        List<Cycle> available = cycleService.getAvailableCycles();
        if (available.isEmpty()) {
            System.out.println("No cycles available.");
            return;
        }
        available.forEach(c -> System.out.println(c.getId() + " | " + c.getModel() + " | owner=" + c.getOwnerId() + " | at " + c.getLocation()));
        System.out.print("Enter cycle ID to borrow (or blank to cancel): ");
        String id = scanner.nextLine().trim();
        if (!id.isEmpty()) {
            cycleService.borrowCycle(studentId, id);
        }
    }

    public static void returnCycle(Scanner scanner, String studentId, CycleService cycleService) {
        System.out.print("Enter cycle ID to return: ");
        String id = scanner.nextLine().trim();
        cycleService.returnCycle(studentId, id);
    }

    public static void history(Scanner scanner, String studentId, HistoryService historyService) {
        historyService.printHistoryForStudent(studentId);
    }

    public static void search(Scanner scanner, String studentId, CycleService cycleService) {
        System.out.print("Search by model (blank to skip): ");
        String model = scanner.nextLine();
        System.out.print("Search by location (blank to skip): ");
        String loc = scanner.nextLine();
        System.out.print("Search by owner email (blank to skip): ");
        String owner = scanner.nextLine();
        List<Cycle> results = cycleService.search(model, loc, owner);
        if (results.isEmpty()) {
            System.out.println("No matches.");
        } else {
            results.forEach(c -> System.out.println(c.getId() + " | " + c.getModel() + " | owner=" + c.getOwnerId() + " | at " + c.getLocation() + " | available=" + c.isAvailable()));
        }
    }
}
