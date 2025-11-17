import java.sql.*;
public class StatementExample {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/final"; 
        String user = "root";
        String password = "password";
        try (Connection conn = DriverManager.getConnection(url, user, password);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM employ")) 
        {
            System.out.println("--- Employee Records ---");
            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                String Dept = rs.getString("Department");
                System.out.println("ID: " + id + ", Name: " + name + ", Department: " + Dept);
            }
        } catch (SQLException e) {
            System.err.println("Database Error Occurred:");
            e.printStackTrace();
        }
    }
}
