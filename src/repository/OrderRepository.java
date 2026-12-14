
package repository;

import database.DBconnection;
import model.*;
import java.sql.*;
import java.util.ArrayList;

public class OrderRepository {

    public int createOrder(int studentId, double total) {

        String sql = "INSERT INTO orders(student_id,total_amount,status,token_number) VALUES(?,?,?,?)";

        try (Connection con = DBconnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setInt(1, studentId);
            ps.setDouble(2, total);
            ps.setString(3, "PLACED");
            ps.setString(4, "PENDING");

            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();

            if (rs.next()) return rs.getInt(1);

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return -1;
    }

    public void addOrderItems(int orderId, ArrayList<OrderItem> items) {

        String sql = "INSERT INTO order_items(order_id,menu_item_id,quantity,price) VALUES(?,?,?,?)";

        try (Connection con = DBconnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            for (OrderItem item : items) {

                ps.setInt(1, orderId);
                ps.setInt(2, item.getItem().getId());
                ps.setInt(3, item.getQuantity());
                ps.setDouble(4, item.getPrice());

                ps.addBatch();
            }

            ps.executeBatch();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updateToken(int orderId, String token) {

        String sql = "UPDATE orders SET token_number=? WHERE order_id=?";

        try (Connection con = DBconnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, token);
            ps.setInt(2, orderId);
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updateStatus(int orderId, String status) {

        String sql = "UPDATE orders SET status=? WHERE order_id=?";

        try (Connection con = DBconnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, status);
            ps.setInt(2, orderId);
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public ArrayList<Order> getAllOrders() {

        ArrayList<Order> orders = new ArrayList<>();

        String sql = "SELECT * FROM orders ORDER BY order_id DESC";

        try (Connection con = DBconnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Order order = createOrderObject(con, rs);
                orders.add(order);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return orders;
    }

    // NEW METHOD: Fetch only pending orders
    public ArrayList<Order> getPendingOrders() {

        ArrayList<Order> orders = new ArrayList<>();

        String sql = "SELECT * FROM orders WHERE status = 'PLACED' ORDER BY order_id DESC";

        try (Connection con = DBconnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Order order = createOrderObject(con, rs);
                orders.add(order);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return orders;
    }

    public ArrayList<Order> getOrdersByStudent(int studentId) {

        ArrayList<Order> orders = new ArrayList<>();

        String sql = "SELECT * FROM orders WHERE student_id=? ORDER BY order_id DESC";

        try (Connection con = DBconnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, studentId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                orders.add(createOrderObject(con, rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return orders;
    }
public Order getOrder(int orderId) {

    String sql = "SELECT * FROM orders WHERE order_id = ?";

    try (Connection con = DBconnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setInt(1, orderId);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            return createOrderObject(con, rs);
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return null;
}
    private Order createOrderObject(Connection con, ResultSet rs)
            throws SQLException {

        int orderId = rs.getInt("order_id");

        ArrayList<OrderItem> items = new ArrayList<>();

        String itemSql =
            "SELECT oi.quantity, oi.price, m.id, m.name, m.category, m.available " +
            "FROM order_items oi JOIN menu_items m ON oi.menu_item_id=m.id " +
            "WHERE oi.order_id=?";

        try (PreparedStatement ps = con.prepareStatement(itemSql)) {

            ps.setInt(1, orderId);

            ResultSet itemRs = ps.executeQuery();

            while (itemRs.next()) {

                MenuItem menu = new MenuItem(
                    itemRs.getInt("id"),
                    itemRs.getString("name"),
                    itemRs.getDouble("price"),
                    Category.valueOf(itemRs.getString("category")),
                    itemRs.getBoolean("available")
                );

                OrderItem item =
                    new OrderItem(menu, itemRs.getInt("quantity"));

                items.add(item);
            }
        }

        String tokenText = rs.getString("token_number");
        int tokenNumber = 0;

        if (tokenText != null && tokenText.startsWith("T")) {
            tokenNumber = Integer.parseInt(tokenText.substring(1));
        }

        DigitalToken token =
            new DigitalToken(tokenNumber, orderId);

        return new Order(
            orderId,
            rs.getInt("student_id"),
            items,
            rs.getDouble("total_amount"),
            rs.getString("status"),
            token
        );
    }
    public void addStatusHistory(OrderStatusHistory history) {

    String sql = "INSERT INTO order_status_history(order_id, status, update_time) VALUES(?,?,?)";

    try (Connection con = DBconnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setInt(1, history.getOrderId());
        ps.setString(2, history.getStatus());
        ps.setTimestamp(3, Timestamp.valueOf(history.getUpdateTime()));

        ps.executeUpdate();

    } catch (SQLException e) {
        e.printStackTrace();
    }
}
public ArrayList<OrderStatusHistory> getStatusHistory(int orderId) {

    ArrayList<OrderStatusHistory> historyList = new ArrayList<>();

    String sql = "SELECT * FROM order_status_history WHERE order_id = ? ORDER BY history_id";

    try (Connection con = DBconnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setInt(1, orderId);

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {

            historyList.add(new OrderStatusHistory(
                rs.getInt("order_id"),
                rs.getString("status"),
                rs.getTimestamp("update_time").toString()
            ));
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return historyList;
}
}
