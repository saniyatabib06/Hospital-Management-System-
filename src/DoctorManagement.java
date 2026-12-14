
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class DoctorManagement {

    private final Scanner sc;

    public DoctorManagement(Scanner sc) {
        this.sc = sc;
    }

    // ADD DOCTOR
    public void addDoctor() {

        System.out.println("\n===== ADD DOCTOR =====");

        System.out.print("Enter Doctor Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Specialization: ");
        String specialization = sc.nextLine();

        System.out.print("Enter Phone: ");
        String phone = sc.nextLine();

        System.out.print("Enter Consultation Fee: ");
        double fee = Double.parseDouble(sc.nextLine());

        String sql = "INSERT INTO Doctor "
                + "(name, specialization, phone, consultation_fee) "
                + "VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection(false);
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.setString(2, specialization);
            ps.setString(3, phone);
            ps.setDouble(4, fee);

            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("Doctor Added Successfully!");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid consultation fee!");
        }
    }

    // DISPLAY DOCTORS
    public void displayDoctors() {

        String sql = "SELECT * FROM Doctor";

        try (Connection con = DBConnection.getConnection(false);
             PreparedStatement ps = con.prepareStatement(sql);
             java.sql.ResultSet rs = ps.executeQuery()) {

            System.out.println("\n===== DOCTOR LIST =====");

            while (rs.next()) {

                System.out.println("-------------------------");
                System.out.println("Doctor ID: " + rs.getInt("doctor_id"));
                System.out.println("Name: " + rs.getString("name"));
                System.out.println("Specialization: " + rs.getString("specialization"));
                System.out.println("Phone: " + rs.getString("phone"));
                System.out.println("Consultation Fee: " + rs.getDouble("consultation_fee"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // SEARCH DOCTOR BY SPECIALIZATION
    public void searchDoctorBySpecialization() {

        System.out.print("\nEnter Specialization: ");
        String specialization = sc.nextLine();

        String sql = "SELECT * FROM Doctor WHERE specialization = ?";

        try (Connection con = DBConnection.getConnection(false);
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, specialization);

            try (java.sql.ResultSet rs = ps.executeQuery()) {

                boolean found = false;

                while (rs.next()) {

                    found = true;

                    System.out.println("\n===== DOCTOR DETAILS =====");
                    System.out.println("Doctor ID: " + rs.getInt("doctor_id"));
                    System.out.println("Name: " + rs.getString("name"));
                    System.out.println("Specialization: " + rs.getString("specialization"));
                    System.out.println("Phone: " + rs.getString("phone"));
                    System.out.println("Consultation Fee: " + rs.getDouble("consultation_fee"));
                }

                if (!found) {
                    System.out.println("No Doctor Found!");
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // UPDATE DOCTOR
    public void updateDoctor() {

        System.out.println("\n===== UPDATE DOCTOR =====");

        System.out.print("Enter Doctor ID: ");
        int id = Integer.parseInt(sc.nextLine());

        System.out.print("Enter New Doctor Name: ");
        String name = sc.nextLine();

        System.out.print("Enter New Specialization: ");
        String specialization = sc.nextLine();

        System.out.print("Enter New Phone: ");
        String phone = sc.nextLine();

        System.out.print("Enter New Consultation Fee: ");
        double fee = Double.parseDouble(sc.nextLine());

        String sql = "UPDATE Doctor SET name=?, specialization=?, phone=?, consultation_fee=? WHERE doctor_id=?";

        try (Connection con = DBConnection.getConnection(false);
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.setString(2, specialization);
            ps.setString(3, phone);
            ps.setDouble(4, fee);
            ps.setInt(5, id);

            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("Doctor Updated Successfully!");
            } else {
                System.out.println("Doctor ID Not Found!");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } catch (NumberFormatException e) {
            System.out.println("Please enter valid ID and fee!");
        }
    }

    // DELETE DOCTOR
    public void deleteDoctor() {

        System.out.println("\n===== DELETE DOCTOR =====");

        System.out.print("Enter Doctor ID: ");
        int id = Integer.parseInt(sc.nextLine());

        String sql = "DELETE FROM Doctor WHERE doctor_id = ?";

        try (Connection con = DBConnection.getConnection(false);
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("Doctor Deleted Successfully!");
            } else {
                System.out.println("Doctor ID Not Found!");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid Doctor ID!");
        }
    }

}
