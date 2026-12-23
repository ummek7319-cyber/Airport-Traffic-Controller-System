package airport;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class DBTest {

    public static void main(String[] args) {

        String[] tables = {
            "flights",
            "flight_history",
            "runways"
        };

        try (Connection con = DBConnection.getConnection();
             Statement stmt = con.createStatement()) {

            System.out.println("DATABASE CONNECTED!");
            System.out.println("------------------------");

            for (String table : tables) {

                try (ResultSet rs = stmt.executeQuery(
                        "SELECT COUNT(*) FROM " + table)) {

                    if (rs.next()) {
                        System.out.println(
                            table + " records: " + rs.getInt(1)
                        );
                    }
                }
            }

            System.out.println("------------------------");
            System.out.println("DATABASE TEST COMPLETED!");

        } catch (Exception e) {
            System.out.println("DATABASE ERROR!");
            e.printStackTrace();
        }
    }
}