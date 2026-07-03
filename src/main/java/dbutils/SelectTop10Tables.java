package dbutils;

import java.sql.Connection;
import java.sql.ResultSetMetaData;
import java.sql.ResultSet ;
import java.sql.Statement;
import java.sql.SQLException;

public class SelectTop10Tables {


    public static void main(String[] args) {

        try {
            Connection con = null; //DBUtils.getConnection();

            Statement stmt = con.createStatement();

            ResultSet rs = stmt.executeQuery("SELECT TOP 10 * FROM Employee");

            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("EMPLOYEE_ID") + ", Name: " + rs.getString("FIRST_Name") + ", Last Name: " + rs.getString("LAST_NAME") );


            }
            rs.close();
            stmt.close();
            con.close();
        }
        catch (SQLException e) {
            e.printStackTrace();
        }
    }

    }