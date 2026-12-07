
import java.sql.*;

public class JDBCConnection {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/college";
        String username = "root";
        String password = "JDBC@2026";

        String query = "SELECT * FROM students";

        System.out.println("================================");
        System.out.println("   JDBC DATABASE CONNECTIVITY");
        System.out.println("================================");

        System.out.println("Database Name: college");
        System.out.println("JDBC URL: " + url);

        try {
            // Load JDBC Driver
            System.out.println("\nLoading JDBC Driver...");

            Class.forName("com.mysql.cj.jdbc.Driver");

            System.out.println("JDBC Driver loaded successfully!");

            // Establish Database Connection
            System.out.println("\nConnecting to MySQL Database...");

            try (Connection con =
                         DriverManager.getConnection(url, username, password)) {

                System.out.println("Database connected successfully!");

                // Create Statement
                System.out.println("\nExecuting SQL Query...");
                System.out.println("Query: " + query);

                try (Statement stmt = con.createStatement();
                     ResultSet rs = stmt.executeQuery(query)) {

                    ResultSetMetaData metadata = rs.getMetaData();
                    int columns = metadata.getColumnCount();

                    boolean found = false;

                    System.out.println("\n----- STUDENT RECORDS -----");

                    // Display Records
                    while (rs.next()) {
                        found = true;

                        for (int i = 1; i <= columns; i++) {
                            System.out.print(
                                    metadata.getColumnName(i) + ": "
                                            + rs.getString(i) + "  ");
                        }

                        System.out.println();
                    }

                    // Check Empty Table
                    if (!found) {
                        System.out.println("No records found.");
                    }
                }
            }

        } catch (ClassNotFoundException e) {
            System.out.println(
                    "ClassNotFoundException: JDBC Driver not available.");

        } catch (SQLInvalidAuthorizationSpecException e) {
            System.out.println("Invalid username or password.");

        } catch (SQLSyntaxErrorException e) {
            System.out.println("SQL Error: " + e.getMessage());

        } catch (SQLNonTransientConnectionException e) {
            System.out.println("Database connection failed: "
                    + e.getMessage());

        } catch (SQLException e) {
            System.out.println("SQL Exception: " + e.getMessage());

        } finally {
            System.out.println("\nDatabase operation completed.");
            System.out.println("================================");
        }
    }
}
