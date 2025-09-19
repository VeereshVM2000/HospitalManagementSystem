package hospital.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Database {
    private static final String URL = "jdbc:sqlite:hospital.db";

    public static Connection connect() throws SQLException {
        return DriverManager.getConnection(URL);
    }

    public static void initialize() {
        try (Connection conn = connect()) {
            conn.createStatement().execute("""
                CREATE TABLE IF NOT EXISTS patients (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    name TEXT NOT NULL,
                    age INTEGER,
                    gender TEXT,
                    address TEXT
                )
            """);

            conn.createStatement().execute("""
                CREATE TABLE IF NOT EXISTS appointments (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    patient_id INTEGER,
                    doctor TEXT,
                    date TEXT,
                    FOREIGN KEY(patient_id) REFERENCES patients(id)
                )
            """);

            conn.createStatement().execute("""
                CREATE TABLE IF NOT EXISTS staff (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    name TEXT NOT NULL,
                    role TEXT,
                    department TEXT
                )
            """);

            System.out.println("✅ Database initialized successfully.");
        } catch (SQLException e) {
            System.out.println("❌ Database init failed: " + e.getMessage());
        }
    }
}
