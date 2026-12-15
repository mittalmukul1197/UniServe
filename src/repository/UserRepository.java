package repository;

import model.User;
import model.Student;
import model.Staff;
import database.DBconnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UserRepository {

    public void addUser(User user) {

        String sql = "INSERT INTO users (id, name, email, password, role, student_id, course, year, employee_id, designation) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = DBconnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, user.getId());
            ps.setString(2, user.getName());
            ps.setString(3, user.getEmail());

            ps.setString(4, user.getPassword());
            ps.setString(5, user.getRole());

            if (user instanceof Student) {

                Student student = (Student) user;

                ps.setString(6, student.getStudentId());
                ps.setString(7, student.getCourse());
                ps.setInt(8, student.getYear());

                ps.setString(9, null);
                ps.setString(10, null);

            } else if (user instanceof Staff) {

                Staff staff = (Staff) user;

                ps.setString(6, null);
                ps.setString(7, null);
                ps.setNull(8, java.sql.Types.INTEGER);

                ps.setString(9, staff.getEmployeeId());
                ps.setString(10, staff.getDesignation());

            }

            ps.executeUpdate();

            System.out.println("User saved in database!");

        } catch (SQLException e) {

            System.out.println("Error adding user!");
            e.printStackTrace();
        }
    }

    public User findByEmail(String email) {

        String sql = "SELECT * FROM users WHERE email = ?";

        try (Connection con = DBconnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, email);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                int id = rs.getInt("id");
                String name = rs.getString("name");
                String userEmail = rs.getString("email");
                String password = rs.getString("password");
                String role = rs.getString("role");

                if (role.equalsIgnoreCase("STUDENT")) {

                    return new Student(
                            id,
                            name,
                            userEmail,
                            password,
                            rs.getString("student_id"),
                            rs.getString("course"),
                            rs.getInt("year")
                    );

                } else if (role.equalsIgnoreCase("STAFF")) {

                    return new Staff(
                            id,
                            name,
                            userEmail,
                            password,
                            rs.getString("employee_id"),
                            rs.getString("designation")
                    );
                }
            }

        } catch (SQLException e) {

            System.out.println("Error finding user!");
            e.printStackTrace();
        }

        return null;
    }

    public boolean emailExists(String email) {

        String sql = "SELECT COUNT(*) FROM users WHERE email = ?";

        try (Connection con = DBconnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, email);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            System.out.println("Error checking email!");
            e.printStackTrace();
        }
        return false;
    }
public boolean studentIdExists(String studentId) {
    String sql = "SELECT COUNT(*) FROM users WHERE student_id = ? AND role = 'STUDENT'";

    try (Connection con = DBconnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setString(1, studentId);
        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            return rs.getInt(1) > 0;
        }

    } catch (SQLException e) {
        System.out.println("Error checking student ID!");
        e.printStackTrace();
    }

    return false;
}
    public int generateId() {

        String sql = "SELECT COALESCE(MAX(id), 0) + 1 FROM users";

        try (Connection con = DBconnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getInt(1);
            }

        } catch (SQLException e) {

            System.out.println("Error generating user ID!");
            e.printStackTrace();
        }

        return -1;
    }
}