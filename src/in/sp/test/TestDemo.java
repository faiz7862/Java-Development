package in.sp.test;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class TestDemo {
    public static void main(String[] args) throws Exception{
        String name = "Akram";
        String email = "akram@gmail.com";
        String gender = "Male";
        String city = "siwan";
        int pincode = 539348;
        Class.forName("com.mysql.cj.jdbc.Driver");
        java.sql.Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc_db", "root", "faiz");
        System.out.println("Connected to database successfully");
        java.sql.PreparedStatement ps = con.prepareStatement("insert into register values ('"+name+"','"+email+"', '"+gender+"', '"+city+"', '"+pincode+"')");
        int i = ps.executeUpdate();
        if(i>0){
            System.out.println("Successfully Inserted");
        }
        else{
            System.out.println("Failed");
        }
        con.close();
    }
}
