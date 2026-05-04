package in.sp.test;

import java.sql.*;

public class ExecuteTestDemo {
    public static void main(String[] args) throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        System.out.println("connecting to database...");
        Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc_db","root","faiz");
        System.out.println("connected to database successfully");
        PreparedStatement pst = conn.prepareStatement("select * from register where gender=?");
        pst.setString(1,"female");
        ResultSet rs = pst.executeQuery();
        while (rs.next()) {
            System.out.println(rs.getString(1)+" "+rs.getString(2)+" "+rs.getString(3)+" "+rs.getString(4)+" "+rs.getString(5));
        }
        while (!rs.next()){
            System.out.println("No data found");
            System.exit(0);
        }
    }
}
