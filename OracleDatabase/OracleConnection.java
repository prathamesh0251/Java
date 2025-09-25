package OracleDatabase;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class OracleConnection {
    public static void main(String[] args) throws Exception {

        // 1. Load the JDBC Driver
        Class.forName("oracle.jdbc.driver.OracleDriver");

        // 2. Create Connection object
        Connection con = DriverManager.getConnection(
            "jdbc:oracle:thin:@localhost:1521:orcl", // JDBC URL
            "system",                                 // Username
            "123"                                     // Password
        );

        // 3. Create JDBC Statement object
        Statement st = con.createStatement();

        // 4. Write the SQL Query
        String query = "SELECT * FROM employee";

        // 5. Execute the query and store the result
        ResultSet rs = st.executeQuery(query);

        // 6. Iterate over the ResultSet and print the data
        while (rs.next()) {
            System.out.println(rs.getInt(1) + " " + rs.getString(2));
        }

        // 7. Close resources
        rs.close();
        st.close();
        con.close();
    }
}
