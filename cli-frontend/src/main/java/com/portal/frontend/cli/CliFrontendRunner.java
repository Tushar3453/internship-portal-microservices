package com.portal.frontend.cli;

import com.portal.frontend.cli.dto.InternshipDTO;
import com.portal.frontend.cli.dto.UserDTO;
import com.portal.frontend.cli.service.ApiService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Scanner;

@Component
public class CliFrontendRunner implements CommandLineRunner {

    @Autowired
    private ApiService apiService;

    private UserDTO loggedInUser = null; // Logged-in user ka data store karne ke liye

    @Override
    public void run(String... args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        System.out.println("=========================================");
        System.out.println("     Welcome to the CLI Frontend         ");
        System.out.println("=========================================");

        while (true) {
            if (loggedInUser == null) {
                handleLoggedOutChoice(scanner);
            } else {
                handleLoggedInChoice(scanner);
            }
        }
    }

    private void handleLoggedOutChoice(Scanner scanner) {
        System.out.println("\n--- MENU ---");
        System.out.println("1. Register");
        System.out.println("2. Login");
        System.out.println("0. Exit");
        System.out.print("Enter your choice: ");
        String choice = scanner.nextLine();

        switch (choice) {
            case "1": handleRegister(scanner); break;
            case "2": handleLogin(scanner); break;
            case "0": System.out.println("Goodbye!"); System.exit(0);
            default: System.out.println("Invalid choice. Please try again.");
        }
    }

    private void handleLoggedInChoice(Scanner scanner) {
        System.out.println("\n--- Welcome, " + loggedInUser.getFullName() + "! ---");
        System.out.println("1. List All Available Internships");
        System.out.println("2. Apply for an Internship");
        System.out.println("3. View My Applied Internships");
        System.out.println("9. Logout");
        System.out.print("Enter your choice: ");
        String choice = scanner.nextLine();

        switch (choice) {
            case "1": handleListInternships(); break;
            case "2": handleApplyForInternship(scanner); break;
            case "3": handleViewMyApplications(); break;
            case "9": loggedInUser = null; System.out.println("Logged out successfully."); break;
            default: System.out.println("Invalid choice. Please try again.");
        }
    }

    private void handleRegister(Scanner scanner) {
        System.out.println("\n--- New User Registration ---");
        System.out.print("Enter Full Name: ");
        String fullName = scanner.nextLine();
        System.out.print("Enter Username: ");
        String username = scanner.nextLine();
        System.out.print("Enter Password: ");
        String password = scanner.nextLine();
        apiService.register(fullName, username, password);
    }

    private void handleLogin(Scanner scanner) {
        System.out.println("\n--- User Login ---");
        System.out.print("Enter Username: ");
        String username = scanner.nextLine();
        System.out.print("Enter Password: ");
        String password = scanner.nextLine();
        loggedInUser = apiService.login(username, password);
        if (loggedInUser != null) {
            System.out.println("-> Login successful!");
        }
    }

    private void handleListInternships() {
        List<InternshipDTO> internships = apiService.getAllInternships();
        System.out.println("\n--- Available Internships ---");
        if (internships.isEmpty()) {
            System.out.println("-> No internships found.");
            return;
        }
        internships.forEach(i ->
            System.out.printf("ID: %-5d | Title: %-30s | Company: %s\n", i.getId(), i.getTitle(), i.getCompany())
        );
    }

    private void handleApplyForInternship(Scanner scanner) {
        try {
            System.out.println("\n--- Apply for an Internship ---");
            System.out.print("Enter the Internship ID you want to apply for: ");
            long internshipId = Long.parseLong(scanner.nextLine());
            apiService.applyForInternship(loggedInUser.getId(), internshipId);
        } catch (NumberFormatException e) {
            System.err.println("Error: Invalid ID format. Please enter a number.");
        }
    }

    private void handleViewMyApplications() {
        System.out.println("\n--- Your Applied Internships ---");
        List<InternshipDTO> appliedInternships = apiService.getAppliedInternships(loggedInUser.getId());
        if (appliedInternships.isEmpty()) {
            System.out.println("-> You have not applied for any internships yet.");
        } else {
            appliedInternships.forEach(i ->
                System.out.printf("Title: %-30s | Company: %s\n", i.getTitle(), i.getCompany())
            );
        }
    }
}