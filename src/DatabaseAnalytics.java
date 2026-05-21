import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.SQLException;

public class DatabaseAnalytics {

   
    private static final String DB_URL = "jdbc:postgresql://localhost:5432/student_management_db";
    private static final String USER = "postgres";
    private static final String PASS = "postgres";

    public static void main(String[] args) {
        
        // SQL query directly interacting with the newly deployed View
        String query = "SELECT student_id, student_name, quiz_score, absences, academic_status " +
                       "FROM v_student_analytics " +
                       "ORDER BY academic_status DESC, student_name ASC;";

        System.out.println("=================================================================");
        System.out.println("  INITIALIZING DATABASE CONNECTION - CLASSLIST ANALYTICS ENGINE  ");
        System.out.println("=================================================================\n");

        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            // Formatted console header output
            System.out.printf("%-10s | %-20s | %-10s | %-10s | %-15s%n", 
                    "ID", "STUDENT NAME", "QUIZ", "ABSENCES", "STATUS");
            System.out.println("--------------------------------------------------------------------------------");

            
            while (rs.next()) {
                int id = rs.getInt("student_id");
                String name = rs.getString("student_name");
                double score = rs.getDouble("quiz_score");
                int absences = rs.getInt("absences");
                String status = rs.getString("academic_status");

                // Print the clean, formatted row tracking data
                System.out.printf("%-10d | %-20s | %-10.2f | %-10d | %-15s%n", 
                        id, name, score, absences, status);
            }
            
            System.out.println("\n--------------------------------------------------------------------------------");
            System.out.println("Data extraction successfully compiled and processed without errors.");

        } catch (SQLException e) {
            System.err.println("Database execution or connection error occurred!");
            e.printStackTrace();
        }
    }
}