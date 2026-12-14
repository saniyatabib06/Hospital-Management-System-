
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class AppointmentManagement {

    private final Scanner sc;

    public AppointmentManagement(Scanner sc) {
        this.sc = sc;
    }

    // BOOK APPOINTMENT
    public void bookAppointment() {

        System.out.println("\n===== BOOK APPOINTMENT =====");

        System.out.print("Enter Patient ID: ");
        int patientId = Integer.parseInt(sc.nextLine());

        System.out.print("Enter Doctor ID: ");
        int doctorId = Integer.parseInt(sc.nextLine());

        System.out.print("Enter Appointment Date (YYYY-MM-DD): ");
        String date = sc.nextLine();

        System.out.print("Enter Appointment Time (HH:MM:SS): ");
        String time = sc.nextLine();

        String sql = "INSERT INTO Appointment "
                + "(patient_id, doctor_id, appointment_date, appointment_time, status) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection(false);
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, patientId);
            ps.setInt(2, doctorId);
            ps.setDate(3, java.sql.Date.valueOf(date));
            ps.setTime(4, java.sql.Time.valueOf(time));
            ps.setString(5, "Booked");

            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("Appointment Booked Successfully!");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } catch (IllegalArgumentException e) {
            System.out.println("Please enter valid date and time!");
        }
    }

    // DISPLAY APPOINTMENTS
    public void displayAppointments() {

        String sql = "SELECT * FROM Appointment";

        try (Connection con = DBConnection.getConnection(false);
             PreparedStatement ps = con.prepareStatement(sql);
             java.sql.ResultSet rs = ps.executeQuery()) {

            System.out.println("\n===== APPOINTMENT LIST =====");

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.println("-------------------------");
                System.out.println("Appointment ID: " + rs.getInt("appointment_id"));
                System.out.println("Patient ID: " + rs.getInt("patient_id"));
                System.out.println("Doctor ID: " + rs.getInt("doctor_id"));
                System.out.println("Date: " + rs.getDate("appointment_date"));
                System.out.println("Time: " + rs.getTime("appointment_time"));
                System.out.println("Status: " + rs.getString("status"));
            }

            if (!found) {
                System.out.println("No Appointments Found!");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // UPDATE APPOINTMENT
    public void updateAppointment() {

        System.out.println("\n===== UPDATE APPOINTMENT =====");

        System.out.print("Enter Appointment ID: ");
        int id = Integer.parseInt(sc.nextLine());

        System.out.print("Enter New Appointment Date (YYYY-MM-DD): ");
        String date = sc.nextLine();

        System.out.print("Enter New Appointment Time (HH:MM:SS): ");
        String time = sc.nextLine();

        System.out.print("Enter New Status: ");
        String status = sc.nextLine();

        String sql = "UPDATE Appointment SET appointment_date=?, "
                + "appointment_time=?, status=? WHERE appointment_id=?";

        try (Connection con = DBConnection.getConnection(false);
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDate(1, java.sql.Date.valueOf(date));
            ps.setTime(2, java.sql.Time.valueOf(time));
            ps.setString(3, status);
            ps.setInt(4, id);

            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("Appointment Updated Successfully!");
            } else {
                System.out.println("Appointment ID Not Found!");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } catch (IllegalArgumentException e) {
            System.out.println("Please enter valid date and time!");
        }
    }

    // CANCEL APPOINTMENT
    public void cancelAppointment() {

        System.out.println("\n===== CANCEL APPOINTMENT =====");

        System.out.print("Enter Appointment ID: ");
        int id = Integer.parseInt(sc.nextLine());

        String sql = "UPDATE Appointment SET status = ? WHERE appointment_id = ?";

        try (Connection con = DBConnection.getConnection(false);
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, "Cancelled");
            ps.setInt(2, id);

            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("Appointment Cancelled Successfully!");
            } else {
                System.out.println("Appointment ID Not Found!");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid Appointment ID!");
        }
    }

}
