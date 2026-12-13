// package repository;
// import java.util.ArrayList;
// import model.Payment;
// public class PaymentRepository {

//     private ArrayList<Payment> payments;

//     public PaymentRepository() {
//         payments = new ArrayList<Payment>();
//     }

//     public void addPayment(Payment payment) {
//         payments.add(payment);
//     }

//     public ArrayList<Payment> getAllPayments() {
//         return payments;
//     }

//     public Payment getPaymentByOrderId(int orderId) {

//         for (Payment payment : payments) {

//             if (payment.getOrderId() == orderId) {
//                 return payment;
//             }
//         }

//         return null;
//     }
// }



package repository;

import database.DBconnection;
import model.Payment;
import java.sql.*;
import java.util.ArrayList;

public class PaymentRepository {

    public void addPayment(Payment payment) {

        String sql = "INSERT INTO payments(order_id,amount,payment_method,payment_status) VALUES(?,?,?,?)";

        try (Connection con = DBconnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, payment.getOrderId());
            ps.setDouble(2, payment.getAmount());
            ps.setString(3, payment.getPaymentMethod());
            ps.setString(4, payment.getPaymentStatus());

            ps.executeUpdate();

            System.out.println("Payment saved in database!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public ArrayList<Payment> getAllPayments() {

        ArrayList<Payment> payments = new ArrayList<>();

        String sql = "SELECT * FROM payments";

        try (Connection con = DBconnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {

                payments.add(new Payment(
                    rs.getInt("payment_id"),
                    rs.getInt("order_id"),
                    rs.getDouble("amount"),
                    rs.getString("payment_method"),
                    rs.getString("payment_status")
                ));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return payments;
    }
}
