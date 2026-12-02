import java.sql.*;
import java.util.Scanner;

public class MediTrackApp {
    private static final Scanner input = new Scanner(System.in);
    private static final String URL = "jdbc:mysql://localhost:3306/meditrack";
    private static final String USER = "root";
    private static final String PASSWORD = "Sakshi@12345";

    public static void main(String[] args) {
        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD)) {
            System.out.println("=== MediTrack Patient Management ===");
            boolean running = true;
            while (running) {
                System.out.println("\\n1. Add patient  2. View patients  3. Search patient  4. Update phone  5. Delete patient  0. Exit");
                System.out.print("Choose: ");
                String choice = input.nextLine().trim();
                try {
                    switch (choice) {
                        case "1": addPatient(con); break;
                        case "2": viewPatients(con); break;
                        case "3": searchPatient(con); break;
                        case "4": updatePhone(con); break;
                        case "5": deletePatient(con); break;
                        case "0": running = false; break;
                        default: System.out.println("Please choose a valid option.");
                    }
                } catch (SQLException ex) {
                    System.out.println("Database operation failed: " + ex.getMessage());
                }
            }
        } catch (SQLException ex) {
            System.out.println("Could not connect to MySQL. Check that MySQL is running and credentials are correct.");
            System.out.println("Details: " + ex.getMessage());
        }
        System.out.println("Thank you for using MediTrack.");
    }

    private static void addPatient(Connection con) throws SQLException {
        System.out.print("Patient name: "); String name = input.nextLine().trim();
        System.out.print("Age: "); int age = Integer.parseInt(input.nextLine().trim());
        System.out.print("Gender: "); String gender = input.nextLine().trim();
        System.out.print("Phone: "); String phone = input.nextLine().trim();
        if (name.isEmpty() || age < 0 || age > 120) { System.out.println("Enter a valid name and age."); return; }
        String sql = "INSERT INTO patients(name, age, gender, phone) VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, name); ps.setInt(2, age); ps.setString(3, gender); ps.setString(4, phone);
            ps.executeUpdate(); System.out.println("Patient added successfully.");
        }
    }

    private static void viewPatients(Connection con) throws SQLException {
        String sql = "SELECT id, name, age, gender, phone FROM patients ORDER BY id";
        try (Statement st = con.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            System.out.println("\\nID | NAME | AGE | GENDER | PHONE");
            while (rs.next()) System.out.printf("%d | %s | %d | %s | %s%n",
                rs.getInt("id"), rs.getString("name"), rs.getInt("age"), rs.getString("gender"), rs.getString("phone"));
        }
    }

    private static void searchPatient(Connection con) throws SQLException {
        System.out.print("Enter patient ID: "); int id = Integer.parseInt(input.nextLine().trim());
        try (PreparedStatement ps = con.prepareStatement("SELECT * FROM patients WHERE id = ?")) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) System.out.printf("ID: %d%nName: %s%nAge: %d%nGender: %s%nPhone: %s%n",
                    rs.getInt("id"), rs.getString("name"), rs.getInt("age"), rs.getString("gender"), rs.getString("phone"));
                else System.out.println("Patient not found.");
            }
        }
    }

    private static void updatePhone(Connection con) throws SQLException {
        System.out.print("Patient ID: "); int id = Integer.parseInt(input.nextLine().trim());
        System.out.print("New phone: "); String phone = input.nextLine().trim();
        try (PreparedStatement ps = con.prepareStatement("UPDATE patients SET phone = ? WHERE id = ?")) {
            ps.setString(1, phone); ps.setInt(2, id);
            System.out.println(ps.executeUpdate() == 1 ? "Phone updated." : "Patient not found.");
        }
    }

    private static void deletePatient(Connection con) throws SQLException {
        System.out.print("Patient ID to delete: "); int id = Integer.parseInt(input.nextLine().trim());
        System.out.print("Confirm delete (yes/no): ");
        if (!input.nextLine().trim().equalsIgnoreCase("yes")) { System.out.println("Delete cancelled."); return; }
        try (PreparedStatement ps = con.prepareStatement("DELETE FROM patients WHERE id = ?")) {
            ps.setInt(1, id); System.out.println(ps.executeUpdate() == 1 ? "Patient deleted." : "Patient not found.");
        }
    }
}