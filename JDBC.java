import java.sql.*;
class Student {
    int roll_no;
    String name_st;
    String address_st;
    String room_no;

    Student(int roll_no, String name_st, String address_st, String room_no) {
        this.roll_no = roll_no;
        this.name_st = name_st;
        this.address_st = address_st;
        this.room_no = room_no;
    }
}

public class JDBC {
    static boolean checkUserAreNot(String username, int pin) throws SQLException {

        boolean temp = false;


            Connection lohithcon = DBConnection.getConnection();

            String query = "SELECT * FROM users WHERE username = ? AND pin = ?";

            PreparedStatement pt = lohithcon.prepareStatement(query);

            pt.setString(1, username);
            pt.setInt(2, pin);

            ResultSet rs = pt.executeQuery();

            if (rs.next()) {
                temp = true;
            }



        return temp;
    }
    static boolean changeuserPIN(String username, int pin) throws SQLException {

        Connection con = DBConnection.getConnection();

        String query = "UPDATE users SET pin = " + pin + " WHERE username = '" + username + "'";

        Statement st = con.createStatement();

        int n = st.executeUpdate(query);

        if (n > 0)
            return true;
        else
            return false;
    }
    static String table_name = "students"; // fixed table name
    static void createTables() {
        try {
            String query = "CREATE TABLE IF NOT EXISTS " + table_name +
                    "(ROLL_NO INT PRIMARY KEY, NAME_ST VARCHAR(20), ADDRESS_ST VARCHAR(20), ROOM_NO VARCHAR(20))";

            Connection conn = DBConnection.getConnection();
            Statement stmt = conn.createStatement();
            stmt.executeUpdate(query);

            System.out.println("Table created successfully");
        } catch (Exception e) {
            System.out.println("Table creation failed!");
            e.printStackTrace();
        }
    }

    // Add student
    static void addStudent(Student s) {
        String query = "INSERT INTO " + table_name + " VALUES (?, ?, ?, ?)";

        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(query);

            ps.setInt(1, s.roll_no);
            ps.setString(2, s.name_st);
            ps.setString(3, s.address_st);
            ps.setString(4, s.room_no);

            ps.executeUpdate();
            System.out.println("Student inserted!");

        } catch (Exception e) {
            System.out.println("Insert failed!");
            e.printStackTrace();
        }
    }

    // Update student name
    static void UpdateStudent(int roll_no, String name_st) {
        try {
            Connection conn = DBConnection.getConnection();
            String query = "UPDATE " + table_name + " SET NAME_ST = ? WHERE ROLL_NO = ?";

            PreparedStatement ps = conn.prepareStatement(query);
            ps.setString(1, name_st);
            ps.setInt(2, roll_no);

            ps.executeUpdate();
            System.out.println("Student updated successfully!");
        } catch (Exception e) {
            System.out.println("Update failed!");
            e.printStackTrace();
        }
    }

    // Delete student
    static void deleteStudent(int roll_no) {
        try {
            String query = "DELETE FROM " + table_name + " WHERE ROLL_NO = ?";
            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, roll_no);
            ps.executeUpdate();

            System.out.println("Student deleted from the database");
        } catch (Exception e) {
            System.out.println("Delete failed!");
            e.printStackTrace();
        }
    }

    // View all students
    static void viewStudents() {
        try {
            String query = "SELECT * FROM " + table_name;
            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(query);

            while (rs.next()) {
                System.out.println(
                        rs.getInt("ROLL_NO") + " " +
                                rs.getString("NAME_ST") + " " +
                                rs.getString("ADDRESS_ST") + " " +
                                rs.getString("ROOM_NO")
                );
            }
        } catch (SQLException e) {
            System.out.println("View students failed");
            e.printStackTrace();
        }
    }

    // View one student
    static void viewOneStudent(int roll_no) {
        try {
            Connection con = DBConnection.getConnection();
            String query = "SELECT * FROM " + table_name + " WHERE ROLL_NO = ?";

            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, roll_no);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println(
                        rs.getInt("ROLL_NO") + " " +
                                rs.getString("NAME_ST") + " " +
                                rs.getString("ADDRESS_ST") + " " +
                                rs.getString("ROOM_NO")
                );
            } else {
                System.out.println("Student not found");
            }

        } catch (SQLException e) {
            System.out.println("View one student failed");
            e.printStackTrace();
        }
    }

    // Count students
    static void countStudents() {
        try {
            String query = "SELECT COUNT(*) FROM " + table_name;
            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(query);

            if (rs.next()) {
                int total = rs.getInt(1);
                System.out.println("Total students = " + total);
            }
        } catch (Exception e) {
            System.out.println("Count failed");
            e.printStackTrace();
        }
    }
}