package Employee;

import java.sql.*;

public class UpdateEmployee {

    public static void main(String[] args) {

    	String url = "jdbc:mysql://localhost:3306/employee";
    	String user = "root";
    	String password = System.getenv("DB_PASSWORD");

        Connection con = null;
        PreparedStatement pstmt = null;

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            con = DriverManager.getConnection(url, user, password);

            pstmt = con.prepareStatement(
                "UPDATE employee SET sal = ? WHERE empno = ?");

            pstmt.setDouble(1, 1000);
            pstmt.setInt(2, 7369);

            int i = pstmt.executeUpdate();

            System.out.println(i + " Record Updated");

        } catch (Exception e) {

            e.printStackTrace();

        } finally {

            try {
                if (pstmt != null) pstmt.close();
                if (con != null) con.close();

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
