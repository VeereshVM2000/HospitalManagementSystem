package hospital.modules;

import hospital.db.Database;
import java.sql.*;
import java.util.Scanner;

public class StaffModule {
    private static Scanner sc = new Scanner(System.in);

    public static void menu() {
        while (true) {
            System.out.println("\n--- Staff Module ---");
            System.out.println("1. Add Staff");
            System.out.println("2. View Staff");
            System.out.println("3. Delete Staff");
            System.out.println("4. Back to Main Menu");
            System.out.print("Choose: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> addStaff();
                case 2 -> viewStaff();
                case 3 -> deleteStaff();
                case 4 -> { return; }
                default -> System.out.println("❌ Invalid choice.");
            }
        }
    }

    private static void addStaff() {
        try (Connection conn = Database.connect()) {
            System.out.print("Enter Name: ");
            String name = sc.nextLine();
            System.out.print("Enter Role: ");
            String role = sc.nextLine();
            System.out.print("Enter Department: ");
            String dept = sc.nextLine();

            PreparedStatement ps = conn.prepareStatement(
                "INSERT INTO staff (name, role, department) VALUES (?, ?, ?)"
            );
            ps.setString(1, name);
            ps.setString(2, role);
            ps.setString(3, dept);
            ps.executeUpdate();

            System.out.println("✅ Staff added.");
        } catch (SQLException e) {
            System.out.println("❌ Error: " + e.getMessage());
        }
    }

    private static void viewStaff() {
        try (Connection conn = Database.connect();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM staff")) {
            System.out.println("\nID | Name | Role | Department");
            while (rs.next()) {
                System.out.printf("%d | %s | %s | %s%n",
                    rs.getInt("id"), rs.getString("name"),
                    rs.getString("role"), rs.getString("department"));
            }
        } catch (SQLException e) {
            System.out.println("❌ Error: " + e.getMessage());
        }
    }

    private static void deleteStaff() {
        try (Connection conn = Database.connect()) {
            System.out.print("Enter Staff ID to delete: ");
            int id = sc.nextInt();

            PreparedStatement ps = conn.prepareStatement("DELETE FROM staff WHERE id=?");
            ps.setInt(1, id);

            if (ps.executeUpdate() > 0)
                System.out.println("✅ Staff deleted.");
            else
                System.out.println("❌ Staff not found.");
        } catch (SQLException e) {
            System.out.println("❌ Error: " + e.getMessage());
        }
    }
}
