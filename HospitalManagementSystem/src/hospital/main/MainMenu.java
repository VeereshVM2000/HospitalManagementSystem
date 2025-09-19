package hospital.main;

import hospital.db.Database;
import hospital.modules.PatientModule;
import hospital.modules.AppointmentModule;
import hospital.modules.StaffModule;

import java.util.Scanner;

public class MainMenu {
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        Database.initialize();

        while (true) {
            System.out.println("\n=== Hospital Management System ===");
            System.out.println("1. Patient Module");
            System.out.println("2. Appointment Module");
            System.out.println("3. Staff Module");
            System.out.println("4. Exit");
            System.out.print("Choose: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> PatientModule.menu();
                case 2 -> AppointmentModule.menu();
                case 3 -> StaffModule.menu();
                case 4 -> {
                    System.out.println("👋 Goodbye!");
                    return;
                }
                default -> System.out.println("❌ Invalid choice.");
            }
        }
    }
}

