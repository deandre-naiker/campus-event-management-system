// Main.java where the whole program runs
package main;
// we import the files used
import model.Staff;
import model.Student;
import model.User;
import service.EventManager;

import java.util.Scanner;


public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        EventManager eventManager = new EventManager();

        // loads saved data when the system starts
        eventManager.loadData();

        System.out.println(" Welcome to Richfield Campus Event Management System!");

        // we ask the user to select a role
        System.out.println("\nSelect your role:");
        System.out.println("1. Student");
        System.out.println("2. Staff");
        System.out.print("Enter choice: ");

        // this handles the login and displays the correct user interface
        int roleChoice = -1;
        try {
            roleChoice = Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Exiting.");  // validation
            return;
        }


        // this is for the student role
        if (roleChoice == 1) {
            // Create a default student for demo purposes
            User currentUser = new Student("S001", "Student User");
            System.out.println("\nWelcome, " + currentUser.getName() +
                    "! (" + currentUser.getRole() + ")");
            showStudentMenu(scanner, eventManager, (Student) currentUser);
        }
        // this is for the staff role
        else if (roleChoice == 2) {
            User currentUser = new Staff("ST001", "Staff User");
            System.out.println("\nWelcome, " + currentUser.getName() +
                    "! (" + currentUser.getRole() + ")");
            showStaffMenu(scanner, eventManager, (Staff) currentUser);
        } else {
            System.out.println("Invalid role. Exiting.");  // validation
            return;
        }

        scanner.close();
        System.out.println("\nGoodbye!");
    }

    // the staff menu
    private static void showStaffMenu(Scanner scanner,
                                      EventManager eventManager,
                                      Staff staff) {
        boolean running = true;
        while (running) {
            System.out.println("\n--- Staff Menu ---");
            System.out.println("1. Create Event");
            System.out.println("2. Update Event");
            System.out.println("3. Cancel Event");
            System.out.println("4. View Events");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            switch (scanner.nextLine().trim()) {
                case "1": eventManager.createEvent(scanner); break;
                case "2": eventManager.updateEvent(scanner); break;
                case "3": eventManager.cancelEvent(scanner); break;
                case "4": eventManager.viewAllEvents(scanner); break;
                case "5": System.out.println("Exiting Staff Menu...");
                    running = false;
                    break;
                default: System.out.println("Invalid choice."); //validation
            }
        }
    }

    // the student menu
    private static void showStudentMenu(Scanner scanner,
                                        EventManager eventManager,
                                        Student student) {
        boolean running = true;
        while (running) {
            System.out.println("\n--- Student Menu ---");
            System.out.println("1. View Events");
            System.out.println("2. Register for Event");
            System.out.println("3. Cancel Registration");
            System.out.println("4. Search Events");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            switch (scanner.nextLine().trim()) {
                case "1": eventManager.viewAllEvents(scanner); break;
                case "2": eventManager.registerStudent(scanner, student); break;
                case "3": eventManager.cancelRegistration(scanner, student); break;
                case "4": eventManager.searchEvents(scanner); break;
                case "5": System.out.println("Exiting Student Menu...");
                    running = false;
                    break;
                default: System.out.println("Invalid choice."); // validation, will end program
            }
        }
    }
}