package Employee;
import java.sql.*;
import java.util.Scanner;

public class DeleteEmployee {

    public static void main(String[] args) {

    	String url = "jdbc:mysql://localhost:3306/employee";
    	String user = "root";
    	String password = System.getenv("DB_PASSWORD");

        Connection con = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {

            // Load and register
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Connection
            con = DriverManager.getConnection(url, user, password);
            // PreparedStatement
            pstmt = con.prepareStatement(
                "DELETE FROM Employee WHERE EMPNO = ?"
            );

            System.out.println("Enter the id:");

            pstmt.setInt(1, new Scanner(System.in).nextInt());

           int i= pstmt.executeUpdate();

            System.out.println( i + " record deleted");

        }
        catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }
        finally {

            if (rs != null) {
                try {
                    rs.close();
                }
                catch (SQLException e) {
                    e.printStackTrace();
                }
            }

            if (pstmt != null) {
                try {
                    pstmt.close();
                }
                catch (SQLException e) {
                    e.printStackTrace();
                }
            }

            if (con != null) {
                try {
                    con.close();
                }
                catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }
}