
package service;

import database.DBconnection;
import java.sql.*;

public class ReportService {

    public void generateReport() {

        String totalOrders =
            "SELECT COUNT(*) FROM orders";

        String revenue =
            "SELECT COALESCE(SUM(amount),0) FROM payments WHERE payment_status='SUCCESS'";

        String completedOrders =
            "SELECT COUNT(*) FROM orders WHERE status='READY' OR status='COMPLETED'";

        String pendingOrders =
            "SELECT COUNT(*) FROM orders WHERE status IN ('PLACED','ACCEPTED','PREPARING')";

        try (Connection con = DBconnection.getConnection()) {

            if (con == null) {
                System.out.println("Database not connected!");
                return;
            }

            Statement st = con.createStatement();

            ResultSet rs1 = st.executeQuery(totalOrders);
            rs1.next();
            int total = rs1.getInt(1);

            ResultSet rs2 = st.executeQuery(revenue);
            rs2.next();
            double sales = rs2.getDouble(1);

            ResultSet rs3 = st.executeQuery(completedOrders);
            rs3.next();
            int completed = rs3.getInt(1);

            ResultSet rs4 = st.executeQuery(pendingOrders);
            rs4.next();
            int pending = rs4.getInt(1);

            System.out.println("\n========== SALES REPORT ==========");
            System.out.println("Total Orders: " + total);
            System.out.println("Total Revenue: Rs. " + sales);
            System.out.println("Completed Orders: " + completed);
            System.out.println("Pending Orders: " + pending);
            System.out.println("==================================");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
