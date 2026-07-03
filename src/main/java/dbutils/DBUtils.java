package dbutils;

import java.io.FileInputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;

public class DBUtils {

    private static Connection connection;

    public static Connection getConnection() throws Exception {

        String env = System.getProperty("env", "qa");

        Properties pro = new Properties();

        FileInputStream fis = new FileInputStream(
                System.getProperty("user.dir")
                        + "/src/test/resources/config/"
                        + env
                        + ".properties");

        pro.load(fis);

        String serverUrl = pro.getProperty("db_url");
        String dbName = pro.getProperty("db_name");
        String dbUser = pro.getProperty("db_user");
        String dbPassword = pro.getProperty("db_password");

        String url =
                "jdbc:sqlserver://" + serverUrl + ";"
                        + "databaseName=" + dbName + ";"
                        + "encrypt=true;"
                        + "trustServerCertificate=true";

        connection = DriverManager.getConnection(
                url,
                dbUser,
                dbPassword);

        System.out.println("Connected to Database Successfully");
        return connection;
    }

    public List<Map<String, String>> executeQuery(String query)
            throws Exception {

        Connection con = getConnection();
        Statement stmt = con.createStatement();
        ResultSet rs = stmt.executeQuery(query);
        ResultSetMetaData metaData = rs.getMetaData();

        int columnCount = metaData.getColumnCount();
        List<Map<String, String>> results = new ArrayList<>();
        while (rs.next()) {
            Map<String, String> row = new HashMap<>();
            for (int i = 1; i <= columnCount; i++) {
                row.put(
                        metaData.getColumnName(i),
                        rs.getString(i));
            }
            results.add(row);
        }

        rs.close();
        stmt.close();
        return results;
    }
}