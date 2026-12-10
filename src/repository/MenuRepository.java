// package repository;

// import model.MenuItem;
// import java.util.ArrayList;

// public class MenuRepository {

//     private ArrayList<MenuItem> menuList = new ArrayList<>();

//     public void addItem(MenuItem item) {

//         menuList.add(item);
//     }

//     public ArrayList<MenuItem> getAllItems() {

//         return menuList;
//     }

//     public MenuItem findById(int id) {

//         for (MenuItem item : menuList) {

//             if (item.getId() == id) {

//                 return item;
//             }
//         }

//         return null;
//     }

//     public void removeItem(int id) {

//         MenuItem item = findById(id);

//         if (item != null) {

//             menuList.remove(item);
//         }
//     }

//     public int generateId() {

//         return menuList.size() + 1;
//     }
// }


package repository;

import model.MenuItem;
import model.Category;
import database.DBconnection;

import java.sql.*;
import java.util.ArrayList;

public class MenuRepository {

    public int addItem(String name, double price, Category category) {
        String sql = "INSERT INTO menu_items(name, price, category, available) VALUES (?, ?, ?, ?)";
        try (Connection con = DBconnection.getConnection()) {
            if (con == null) return -1;
            PreparedStatement ps = con.prepareStatement(
                    sql, Statement.RETURN_GENERATED_KEYS
            );
            ps.setString(1, name);
            ps.setDouble(2, price);
            ps.setString(3, category.name());
            ps.setBoolean(4, true);
            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();

            if (rs.next()) {
                return rs.getInt(1);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return -1;
    }


    // DISPLAY ALL FOOD ITEMS
    public ArrayList<MenuItem> getAllItems() {

        ArrayList<MenuItem> menuList = new ArrayList<>();

        String sql = "SELECT * FROM menu_items";

        try (Connection con = DBconnection.getConnection()) {

            if (con == null) return menuList;

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {

                MenuItem item = new MenuItem(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getDouble("price"),
                        Category.valueOf(rs.getString("category")),
                        rs.getBoolean("available")
                );

                menuList.add(item);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return menuList;
    }


    // FIND FOOD BY ID
    public MenuItem findById(int id) {

        String sql = "SELECT * FROM menu_items WHERE id = ?";

        try (Connection con = DBconnection.getConnection()) {

            if (con == null) return null;

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                return new MenuItem(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getDouble("price"),
                        Category.valueOf(rs.getString("category")),
                        rs.getBoolean("available")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }


    // REMOVE FOOD
    public void removeItem(int id) {

        String sql = "DELETE FROM menu_items WHERE id = ?";

        try (Connection con = DBconnection.getConnection()) {

            if (con == null) return;

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


    // UPDATE FOOD PRICE
    public void updatePrice(int id, double price) {

        String sql = "UPDATE menu_items SET price = ? WHERE id = ?";

        try (Connection con = DBconnection.getConnection()) {

            if (con == null) return;

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setDouble(1, price);
            ps.setInt(2, id);

            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

}