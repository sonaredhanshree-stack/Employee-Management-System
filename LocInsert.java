package Employee;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class LocInsert {
    public static void main(String[] args) {

    	String url = "jdbc:mysql://localhost:3306/employee";
    	String user = "root";
    	String password = System.getenv("DB_PASSWORD");

        Connection con = null;
        PreparedStatement pstmt = null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(url, user, password);

            pstmt = con.prepareStatement("insert into location values(?,?,?)");

            pstmt.setInt(1, 10);
            pstmt.setString(2, "ACCOUNTING");
            pstmt.setString(3, "NEW YORK");
            pstmt.addBatch();

            pstmt.setInt(1, 20);
            pstmt.setString(2, "RESEARCH");
            pstmt.setString(3, "DALLAS");
            pstmt.addBatch();

            pstmt.setInt(1, 30);
            pstmt.setString(2, "SALES");
            pstmt.setString(3, "CHICAGO");
            pstmt.addBatch();

            pstmt.setInt(1, 40);
            pstmt.setString(2, "OPERATIONS");
            pstmt.setString(3, "BOSTON");
            pstmt.addBatch();

            int[] arr = pstmt.executeBatch();

            System.out.println(arr.length + " records inserted");

        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();

        } finally {
            if (pstmt != null) {
                try {
                    pstmt.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }

            if (con != null) {
                try {
                    con.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }
}
