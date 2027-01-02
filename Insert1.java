package Employee;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Date;
import java.sql.Types;

public class Insert1 {
    public static void main(String[] args) {

    	String url = "jdbc:mysql://localhost:3306/employee";
    	String user = "root";
    	String password = System.getenv("DB_PASSWORD");

        Connection con = null;
        PreparedStatement pstmt = null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(url, user, password);

            pstmt = con.prepareStatement("insert into employee values(?,?,?,?,?,?,?,?)");

            pstmt.setInt(1, 7369);
            pstmt.setString(2, "SMITH");
            pstmt.setString(3, "CLERK");
            pstmt.setInt(4, 7902);
            pstmt.setDate(5, Date.valueOf("1980-12-17"));
            pstmt.setInt(6, 800);
            pstmt.setNull(7, Types.INTEGER);
            pstmt.setInt(8, 20);
            pstmt.addBatch();

            pstmt.setInt(1, 7499);
            pstmt.setString(2, "ALLEN");
            pstmt.setString(3, "SALESMAN");
            pstmt.setInt(4, 7698);
            pstmt.setDate(5, Date.valueOf("1981-02-20"));
            pstmt.setInt(6, 1600);
            pstmt.setInt(7, 300);
            pstmt.setInt(8, 30);
            pstmt.addBatch();

            pstmt.setInt(1, 7521);
            pstmt.setString(2, "WARD");
            pstmt.setString(3, "SALESMAN");
            pstmt.setInt(4, 7698);
            pstmt.setDate(5, Date.valueOf("1981-02-22"));
            pstmt.setInt(6, 1250);
            pstmt.setInt(7, 500);
            pstmt.setInt(8, 30);
            pstmt.addBatch();

            pstmt.setInt(1, 7566);
            pstmt.setString(2, "JONES");
            pstmt.setString(3, "MANAGER");
            pstmt.setInt(4, 7839);
            pstmt.setDate(5, Date.valueOf("1981-04-02"));
            pstmt.setInt(6, 2975);
            pstmt.setNull(7, Types.INTEGER);
            pstmt.setInt(8, 20);
            pstmt.addBatch();

            pstmt.setInt(1, 7654);
            pstmt.setString(2, "MARTIN");
            pstmt.setString(3, "SALESMAN");
            pstmt.setInt(4, 7698);
            pstmt.setDate(5, Date.valueOf("1981-09-28"));
            pstmt.setInt(6, 1250);
            pstmt.setInt(7, 1400);
            pstmt.setInt(8, 30);
            pstmt.addBatch();

            pstmt.setInt(1, 7698);
            pstmt.setString(2, "BLAKE");
            pstmt.setString(3, "MANAGER");
            pstmt.setInt(4, 7839);
            pstmt.setDate(5, Date.valueOf("1981-05-01"));
            pstmt.setInt(6, 2850);
            pstmt.setNull(7, Types.INTEGER);
            pstmt.setInt(8, 30);
            pstmt.addBatch();

            pstmt.setInt(1, 7782);
            pstmt.setString(2, "CLARK");
            pstmt.setString(3, "MANAGER");
            pstmt.setInt(4, 7839);
            pstmt.setDate(5, Date.valueOf("1981-06-09"));
            pstmt.setInt(6, 2450);
            pstmt.setNull(7, Types.INTEGER);
            pstmt.setInt(8, 10);
            pstmt.addBatch();

            pstmt.setInt(1, 7788);
            pstmt.setString(2, "SCOTT");
            pstmt.setString(3, "ANALYST");
            pstmt.setInt(4, 7566);
            pstmt.setDate(5, Date.valueOf("1987-04-19"));
            pstmt.setInt(6, 3000);
            pstmt.setNull(7, Types.INTEGER);
            pstmt.setInt(8, 20);
            pstmt.addBatch();

            pstmt.setInt(1, 7839);
            pstmt.setString(2, "KING");
            pstmt.setString(3, "PRESIDENT");
            pstmt.setNull(4, Types.INTEGER);
            pstmt.setDate(5, Date.valueOf("1981-11-17"));
            pstmt.setInt(6, 5000);
            pstmt.setNull(7, Types.INTEGER);
            pstmt.setInt(8, 10);
            pstmt.addBatch();

            pstmt.setInt(1, 7844);
            pstmt.setString(2, "TURNER");
            pstmt.setString(3, "SALESMAN");
            pstmt.setInt(4, 7698);
            pstmt.setDate(5, Date.valueOf("1981-09-08"));
            pstmt.setInt(6, 1500);
            pstmt.setInt(7, 0);
            pstmt.setInt(8, 30);
            pstmt.addBatch();

            pstmt.setInt(1, 7876);
            pstmt.setString(2, "ADAMS");
            pstmt.setString(3, "CLERK");
            pstmt.setInt(4, 7788);
            pstmt.setDate(5, Date.valueOf("1987-05-23"));
            pstmt.setInt(6, 1100);
            pstmt.setNull(7, Types.INTEGER);
            pstmt.setInt(8, 20);
            pstmt.addBatch();

            pstmt.setInt(1, 7900);
            pstmt.setString(2, "JAMES");
            pstmt.setString(3, "CLERK");
            pstmt.setInt(4, 7698);
            pstmt.setDate(5, Date.valueOf("1981-12-03"));
            pstmt.setInt(6, 950);
            pstmt.setNull(7, Types.INTEGER);
            pstmt.setInt(8, 30);
            pstmt.addBatch();

            pstmt.setInt(1, 7902);
            pstmt.setString(2, "FORD");
            pstmt.setString(3, "ANALYST");
            pstmt.setInt(4, 7566);
            pstmt.setDate(5, Date.valueOf("1981-12-03"));
            pstmt.setInt(6, 3000);
            pstmt.setNull(7, Types.INTEGER);
            pstmt.setInt(8, 20);
            pstmt.addBatch();

            pstmt.setInt(1, 7934);
            pstmt.setString(2, "MILLER");
            pstmt.setString(3, "CLERK");
            pstmt.setInt(4, 7782);
            pstmt.setDate(5, Date.valueOf("1982-01-23"));
            pstmt.setInt(6, 1300);
            pstmt.setNull(7, Types.INTEGER);
            pstmt.setInt(8, 10);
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