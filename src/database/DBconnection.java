package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBconnection {

    private static final String url =
            "jdbc:mysql://localhost:3306/uniserve";

    private static final String user = "root";

    private static final String password = "Dbms1234????";

    public static Connection getConnection() {

        Connection con = null;

        try {

            con = DriverManager.getConnection(
                    url, user, password);

            System.out.println("Database Connected!");

        } catch (SQLException e) {

            System.out.println("Database Connection Failed!");
            e.printStackTrace();
        }

        return con;
    }
}