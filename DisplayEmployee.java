package Employee;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DisplayEmployee {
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
            pstmt = con.prepareStatement(
                "select * from employee"
            );


            rs = pstmt.executeQuery();

            boolean found = false;

            while (rs.next()) {

                found = true;

                System.out.println("Employee ID: " + rs.getInt("empno"));
                System.out.println("Employee Name: " + rs.getString("ename"));
                System.out.println("Job: " + rs.getString("job"));
                System.out.println("Manager ID: " + rs.getInt("mgr"));
                System.out.println("Hire Date: " + rs.getDate("hiredate"));
                System.out.println("Salary: " + rs.getDouble("sal"));
                System.out.println("Commission: " + rs.getDouble("comm"));
                System.out.println("Department No: " + rs.getInt("deptno"));

                System.out.println("-------------------------");
            }

            if (!found) {
                System.out.println("Employee not found");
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

