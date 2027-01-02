package Employee;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class SearchEmployee2 {
    public static void main(String[] args) {

    	String url = "jdbc:mysql://localhost:3306/employee";
    	String user = "root";
    	String password = System.getenv("DB_PASSWORD");

        Connection con = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            con = DriverManager.getConnection(url, user, password);
            
            pstmt = con.prepareStatement("select * from employee where empno=?");

            
            pstmt.setInt(1, 7369);
            rs = pstmt.executeQuery();

            if (rs.next()) {
                System.out.println(rs.getInt("empno") + " " + rs.getString("ename") + " " + rs.getString("job"));
            }
            rs.close();

            
            pstmt.setInt(1, 7499);
            rs = pstmt.executeQuery();

            if (rs.next()) {
                System.out.println(rs.getInt("empno") + " " + rs.getString("ename") + " " +rs.getString("job"));
            }
            rs.close();

       
            pstmt.setInt(1, 7521);
            rs = pstmt.executeQuery();

            if (rs.next()) {
                System.out.println(rs.getInt("empno") + " " +rs.getString("ename") + " " +rs.getString("job"));
            }
            rs.close();

            
            pstmt.setInt(1, 7566);
            rs = pstmt.executeQuery();

            if (rs.next()) {
                System.out.println(rs.getInt("empno") + " " +rs.getString("ename") + " " + rs.getString("job"));
            }
            rs.close();

            
            pstmt.setInt(1, 7654);
            rs = pstmt.executeQuery();

            if (rs.next()) {
                System.out.println(rs.getInt("empno") + " " +rs.getString("ename") + " " +rs.getString("job"));
            }

        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();

        } finally {

            if (rs != null) {
                try {
                    rs.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }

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
