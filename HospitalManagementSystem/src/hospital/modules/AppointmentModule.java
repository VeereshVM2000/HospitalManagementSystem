package hospital.modules;

import hospital.db.Database;
import java.sql.*;
import java.util.Scanner;

public class AppointmentModule {
    private static Scanner sc = new Scanner(System.in);

    public static void menu() {
        while (true) {
            System.out.println("\n--- Appointment Module ---");
            System.out.println("1. Schedule Appointment");
            System.out.println("2. View Appointments");
            System.out.println("3. Cancel Appointment");
            System.out.println("4. Back to Main Menu");
            System.out.print("Choose: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> scheduleAppointment();
                case 2 -> viewAppointments();
                case 3 -> cancelAppointment();
                case 4 -> { return; }
                default -> System.out.println("❌ Invalid choice.");
            }
        }
    }

    private static void scheduleAppointment() {
        try (Connection conn = Database.connect()) {
            System.out.print("Enter Patient ID: ");
            int patientId = sc.nextInt(); sc.nextLine();
            System.out.print("Enter Doctor Name: ");
            String doctor = sc.nextLine();
            System.out.print("Enter Date (YYYY-MM-DD): ");
            String date = sc.nextLine();

            PreparedStatement ps = conn.prepareStatement(
                "INSERT INTO appointments (patient_id, doctor, date) VALUES (?, ?, ?)"
            );
            ps.setInt(1, patientId);
            ps.setString(2, doctor);
            ps.setString(3, date);
            ps.executeUpdate();

            System.out.println("✅ Appointment scheduled.");
        } catch (SQLException e) {
            System.out.println("❌ Error: " + e.getMessage());
        }
    }

    private static void viewAppointments() {
        try (Connection conn = Database.connect();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM appointments")) {
            System.out.println("\nID | Patient ID | Doctor | Date");
            while (rs.next()) {
                System.out.printf("%d | %d | %s | %s%n",
                    rs.getInt("id"), rs.getInt("patient_id"),
                    rs.getString("doctor"), rs.getString("date"));
            }
        } catch (SQLException e) {
            System.out.println("❌ Error: " + e.getMessage());
        }
    }

    private static void cancelAppointment() {
        try (Connection conn = Database.connect()) {
            System.out.print("Enter Appointment ID to cancel: ");
            int id = sc.nextInt();

            PreparedStatement ps = conn.prepareStatement("DELETE FROM appointments WHERE id=?");
            ps.setInt(1, id);

            if (ps.executeUpdate() > 0)
                System.out.println("✅ Appointment cancelled.");
            else
                System.out.println("❌ Appointment not found.");
        } catch (SQLException e) {
            System.out.println("❌ Error: " + e.getMessage());
        }
    }
}
