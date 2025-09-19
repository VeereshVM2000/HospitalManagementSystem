package hospital.modules;

import hospital.db.Database;
import java.sql.*;
import java.util.Scanner;

public class PatientModule {
    private static Scanner sc = new Scanner(System.in);

    public static void menu() {
        while (true) {
            System.out.println("\n--- Patient Module ---");
            System.out.println("1. Add Patient");
            System.out.println("2. View Patients");
            System.out.println("3. Update Patient");
            System.out.println("4. Delete Patient");
            System.out.println("5. Back to Main Menu");
            System.out.print("Choose: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> addPatient();
                case 2 -> viewPatients();
                case 3 -> updatePatient();
                case 4 -> deletePatient();
                case 5 -> { return; }
                default -> System.out.println("❌ Invalid choice.");
            }
        }
    }

    private static void addPatient() {
        try (Connection conn = Database.connect()) {
            System.out.print("Enter name: ");
            String name = sc.nextLine();
            System.out.print("Enter age: ");
            int age = sc.nextInt(); sc.nextLine();
            System.out.print("Enter gender: ");
            String gender = sc.nextLine();
            System.out.print("Enter address: ");
            String address = sc.nextLine();

            PreparedStatement ps = conn.prepareStatement(
                "INSERT INTO patients (name, age, gender, address) VALUES (?, ?, ?, ?)"
            );
            ps.setString(1, name);
            ps.setInt(2, age);
            ps.setString(3, gender);
            ps.setString(4, address);
            ps.executeUpdate();

            System.out.println("✅ Patient added.");
        } catch (SQLException e) {
            System.out.println("❌ Error: " + e.getMessage());
        }
    }

    private static void viewPatients() {
        try (Connection conn = Database.connect();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM patients")) {
            System.out.println("\nID | Name | Age | Gender | Address");
            while (rs.next()) {
                System.out.printf("%d | %s | %d | %s | %s%n",
                    rs.getInt("id"), rs.getString("name"),
                    rs.getInt("age"), rs.getString("gender"),
                    rs.getString("address"));
            }
        } catch (SQLException e) {
            System.out.println("❌ Error: " + e.getMessage());
        }
    }

    private static void updatePatient() {
        try (Connection conn = Database.connect()) {
            System.out.print("Enter Patient ID to update: ");
            int id = sc.nextInt(); sc.nextLine();

            System.out.print("New name: ");
            String name = sc.nextLine();
            System.out.print("New age: ");
            int age = sc.nextInt(); sc.nextLine();
            System.out.print("New gender: ");
            String gender = sc.nextLine();
            System.out.print("New address: ");
            String address = sc.nextLine();

            PreparedStatement ps = conn.prepareStatement(
                "UPDATE patients SET name=?, age=?, gender=?, address=? WHERE id=?"
            );
            ps.setString(1, name);
            ps.setInt(2, age);
            ps.setString(3, gender);
            ps.setString(4, address);
            ps.setInt(5, id);

            if (ps.executeUpdate() > 0)
                System.out.println("✅ Patient updated.");
            else
                System.out.println("❌ Patient not found.");
        } catch (SQLException e) {
            System.out.println("❌ Error: " + e.getMessage());
        }
    }

    private static void deletePatient() {
        try (Connection conn = Database.connect()) {
            System.out.print("Enter Patient ID to delete: ");
            int id = sc.nextInt();

            PreparedStatement ps = conn.prepareStatement("DELETE FROM patients WHERE id=?");
            ps.setInt(1, id);

            if (ps.executeUpdate() > 0)
                System.out.println("✅ Patient deleted.");
            else
                System.out.println("❌ Patient not found.");
        } catch (SQLException e) {
            System.out.println("❌ Error: " + e.getMessage());
        }
    }
}

