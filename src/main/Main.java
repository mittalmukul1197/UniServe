
package main;

import java.sql.Connection;
import java.sql.SQLException;
import database.DBconnection;
import console.ConsoleApp;

public class Main {

    public static void main(String[] args) {

        ConsoleApp app = new ConsoleApp();

        Connection con = DBconnection.getConnection();

        if (con == null) {
            System.out.println("Unable to connect to database!");
            return;
        }

        try {
            con.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        app.startApplication();

    }
}
