package Employee;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class SalgradeInsert {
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
                "insert into salgrade values(?,?,?)"
            );

            pstmt.setInt(1, 1);
            pstmt.setInt(2, 700);
            pstmt.setInt(3, 1200);
            pstmt.addBatch();

            pstmt.setInt(1, 2);
            pstmt.setInt(2, 1201);
            pstmt.setInt(3, 1400);
            pstmt.addBatch();

            pstmt.setInt(1, 3);
            pstmt.setInt(2, 1401);
            pstmt.setInt(3, 2000);
            pstmt.addBatch();

            pstmt.setInt(1, 4);
            pstmt.setInt(2, 2001);
            pstmt.setInt(3, 3000);
            pstmt.addBatch();

            pstmt.setInt(1, 5);
            pstmt.setInt(2, 3001);
            pstmt.setInt(3, 9999);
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
