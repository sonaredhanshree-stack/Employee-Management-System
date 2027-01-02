package Employee;

import java.sql.*;
import java.util.Scanner;

public class CallableEmployee {

    public static void main(String[] args) {

    	String url = "jdbc:mysql://localhost:3306/employee";
    	String user = "root";
    	String password = System.getenv("DB_PASSWORD");
    	
        Connection con = null;
        CallableStatement cstmt = null;
        ResultSet rs = null;

        try {

            // Load and register
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Connection
            con = DriverManager.getConnection(url, user, password);

            // CallableStatement
            cstmt = con.prepareCall("{call update_emp(?,?,?)}");

            Scanner sc = new Scanner(System.in);

            System.out.println("Enter Employee ID:");
            int eid = sc.nextInt();

            sc.nextLine();

            System.out.println("Enter Employee Name:");
            String ename = sc.nextLine();

            System.out.println("Enter Salary:");
            double es = sc.nextDouble();

            cstmt.setInt(1, eid);
            cstmt.setString(2, ename);
            cstmt.setDouble(3, es);

            int i = cstmt.executeUpdate();

            System.out.println(i + " Record Updated");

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

            if (cstmt != null) {
                try {
                    cstmt.close();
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