
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class PatientManagement {

    private final Scanner sc;

    public PatientManagement(Scanner sc) {
        this.sc = sc;
    }

    // ADD PATIENT
    public void addPatient() {

        System.out.println("\n===== ADD PATIENT =====");

        System.out.print("Enter Patient Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Age: ");
        int age = Integer.parseInt(sc.nextLine());

        System.out.print("Enter Gender: ");
        String gender = sc.nextLine();

        System.out.print("Enter Phone: ");
        String phone = sc.nextLine();

        System.out.print("Enter Address: ");
        String address = sc.nextLine();

        String sql = "INSERT INTO Patient "
                + "(name, age, gender, phone, address) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection(false);
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.setInt(2, age);
            ps.setString(3, gender);
            ps.setString(4, phone);
            ps.setString(5, address);

            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("Patient Added Successfully!");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid age!");
        }
    }

    // DISPLAY PATIENTS
    public void displayPatients() {

        String sql = "SELECT * FROM Patient";

        try (Connection con = DBConnection.getConnection(false);
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n===== PATIENT LIST =====");

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.println("-------------------------");
                System.out.println("Patient ID: "
                        + rs.getInt("patient_id"));
                System.out.println("Name: "
                        + rs.getString("name"));
                System.out.println("Age: "
                        + rs.getInt("age"));
                System.out.println("Gender: "
                        + rs.getString("gender"));
                System.out.println("Phone: "
                        + rs.getString("phone"));
                System.out.println("Address: "
                        + rs.getString("address"));
            }

            if (!found) {
                System.out.println("No Patient Records Found!");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // SEARCH PATIENT
    public void searchPatient() {

        System.out.println("\n===== SEARCH PATIENT =====");

        System.out.print("Enter Patient ID: ");
        int id = Integer.parseInt(sc.nextLine());

        String sql = "SELECT * FROM Patient WHERE patient_id = ?";

        try (Connection con = DBConnection.getConnection(false);
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    System.out.println("\n===== PATIENT DETAILS =====");
                    System.out.println("Patient ID: " + rs.getInt("patient_id"));
                    System.out.println("Name: " + rs.getString("name"));
                    System.out.println("Age: " + rs.getInt("age"));
                    System.out.println("Gender: " + rs.getString("gender"));
                    System.out.println("Phone: " + rs.getString("phone"));
                    System.out.println("Address: " + rs.getString("address"));

                } else {
                    System.out.println("Patient Not Found!");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid Patient ID!");
        }
    }

    // UPDATE PATIENT
    public void updatePatient() {

        System.out.println("\n===== UPDATE PATIENT =====");

        System.out.print("Enter Patient ID: ");
        int id = Integer.parseInt(sc.nextLine());

        System.out.print("Enter New Name: ");
        String name = sc.nextLine();

        System.out.print("Enter New Age: ");
        int age = Integer.parseInt(sc.nextLine());

        System.out.print("Enter New Gender: ");
        String gender = sc.nextLine();

        System.out.print("Enter New Phone: ");
        String phone = sc.nextLine();

        System.out.print("Enter New Address: ");
        String address = sc.nextLine();

        String sql = "UPDATE Patient SET name=?, age=?, gender=?, "
                + "phone=?, address=? WHERE patient_id=?";

        try (Connection con = DBConnection.getConnection(false);
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.setInt(2, age);
            ps.setString(3, gender);
            ps.setString(4, phone);
            ps.setString(5, address);
            ps.setInt(6, id);

            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("Patient Updated Successfully!");
            } else {
                System.out.println("Patient Not Found!");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // DELETE PATIENT
    public void deletePatient() {

        System.out.println("\n===== DELETE PATIENT =====");

        System.out.print("Enter Patient ID: ");
        int id = Integer.parseInt(sc.nextLine());

        String sql = "DELETE FROM Patient WHERE patient_id = ?";

        try (Connection con = DBConnection.getConnection(false);
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("Patient Deleted Successfully!");
            } else {
                System.out.println("Patient Not Found!");
            }

        } catch (SQLException e) {
            System.out.println("Cannot delete patient. Check linked appointments.");
            e.printStackTrace();
        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid Patient ID!");
        }
    }
}

