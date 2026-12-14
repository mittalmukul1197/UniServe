package main;

import java.sql.Connection;
import java.sql.SQLException;
import database.DBconnection;
import console.ConsoleApp;

public class Main {

    public static void main(String[] args) {

        Connection con = DBconnection.getConnection();

        if (con == null) {
            System.out.println("Unable to connect to database!");
            return;
        }

        System.out.println("Database Connected!");

        try {
            con.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }

        ConsoleApp app = new ConsoleApp();
        app.startApplication();
    }
}