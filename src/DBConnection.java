import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static final String URL =
            "jdbc:mysql://localhost:3306/hospital_db?useSSL=false";

    private static final String USER = "root";

    private static final String PASSWORD =
            System.getenv("HOSPITAL_DB_PASSWORD");

    public static Connection getConnection(boolean showMessage)
            throws SQLException {

        if (PASSWORD == null || PASSWORD.isBlank()) {
            throw new SQLException(
                    "HOSPITAL_DB_PASSWORD environment variable is not set!"
            );
        }

        Connection con = DriverManager.getConnection(
                URL, USER, PASSWORD
        );

        if (showMessage) {
            System.out.println("Database Connected Successfully!");
        }

        return con;
    }
}
