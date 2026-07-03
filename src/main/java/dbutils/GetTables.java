package dbutils;

import java.util.List;
import java.util.Map;

public class GetTables {

    public static void main(String[] args) {
        try {

            System.setProperty("env", "qa");
            DBUtils dbUtils = new DBUtils();
            String query = Queries.employee_data_by_id;
            String.format(query, "5466", "FINANCE");
            //String query = "SELECT first_name AS FULLNAME FROM employee";
            List<Map<String, String>> employees =
                    dbUtils.executeQuery(query);
            for (Map<String, String> row : employees) {
                System.out.println(row);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
