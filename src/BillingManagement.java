
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Date;
import java.util.Scanner;

public class BillingManagement {

    private final Scanner sc;

    public BillingManagement(Scanner sc) {
        this.sc = sc;
    }

    public void generateBill() {

        System.out.println("\n===== GENERATE BILL =====");

        System.out.print("Enter Appointment ID: ");
        int appointmentId = Integer.parseInt(sc.nextLine());

        System.out.print("Enter Consultation Fee: ");
        double consultationFee = Double.parseDouble(sc.nextLine());

        System.out.print("Enter Medicine Charges: ");
        double medicineCharges = Double.parseDouble(sc.nextLine());

        double totalAmount = consultationFee + medicineCharges;

        String sql = "INSERT INTO Billing " +
                "(appointment_id, consultation_fee, medicine_charges, total_amount, bill_date) " +
                "VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection(false);
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, appointmentId);
            ps.setDouble(2, consultationFee);
            ps.setDouble(3, medicineCharges);
            ps.setDouble(4, totalAmount);
            ps.setDate(5, new Date(System.currentTimeMillis()));

            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("Bill Generated Successfully!");
                System.out.println("Total Amount: " + totalAmount);
            }

        } catch (Exception e) {
            System.out.println("Error Generating Bill: " + e.getMessage());
        }
    }

    public void displayBills() {

        String sql = "SELECT * FROM Billing";

        try (Connection con = DBConnection.getConnection(false);
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n===== BILL DETAILS =====");

            boolean found = false;

            while (rs.next()) {
                found = true;

                System.out.println("-------------------------");
                System.out.println("Bill ID: " + rs.getInt("bill_id"));
                System.out.println("Appointment ID: " + rs.getInt("appointment_id"));
                System.out.println("Consultation Fee: " + rs.getDouble("consultation_fee"));
                System.out.println("Medicine Charges: " + rs.getDouble("medicine_charges"));
                System.out.println("Total Amount: " + rs.getDouble("total_amount"));
                System.out.println("Bill Date: " + rs.getDate("bill_date"));
            }

            if (!found) {
                System.out.println("No Bills Found!");
            }

        } catch (Exception e) {
            System.out.println("Error Displaying Bills: " + e.getMessage());
        }
    }
}

