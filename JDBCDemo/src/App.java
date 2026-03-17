
import java.sql.*;
public class App {
static String url = "jdbc:mysql://localhost:3306/jdbc_demo";
static String user = "root";
static String pass = "sysdba@1234C";
public static void main(String[] args) {
insertStudent("Rahul", "rahul@gmail.com");
readStudents();
updateStudent(1, "updated@gmail.com");
deleteStudent(2);
readStudents();
}
// CREATE
static void insertStudent(String name, String email) {
String sql = "INSERT INTO students (name, email) VALUES (?, ?)";
try (Connection con = DriverManager.getConnection(url, user, pass);
PreparedStatement ps = con.prepareStatement(sql)) {
ps.setString(1, name);
ps.setString(2, email);
ps.executeUpdate();
System.out.println("Student inserted");
} catch (Exception e) {
e.printStackTrace();
}
}
// READ
static void readStudents() {
String sql = "SELECT * FROM students";
try (Connection con = DriverManager.getConnection(url, user, pass);
PreparedStatement ps = con.prepareStatement(sql);
ResultSet rs = ps.executeQuery()) {
System.out.println("---- Students ----");
while (rs.next()) {
System.out.println(
rs.getInt("id") + " | " +
rs.getString("name") + " | " +
rs.getString("email")
);
}
} catch (Exception e) {
e.printStackTrace();
}
}
// UPDATE
static void updateStudent(int id, String email) {
String sql = "UPDATE students SET email = ? WHERE id = ?";
try (Connection con = DriverManager.getConnection(url, user, pass);
PreparedStatement ps = con.prepareStatement(sql)) {
ps.setString(1, email);
ps.setInt(2, id);
ps.executeUpdate();
System.out.println("Student updated");
} catch (Exception e) {
e.printStackTrace();
}
}
// DELETE
static void deleteStudent(int id) {
String sql = "DELETE FROM students WHERE id = ?";
try (Connection con = DriverManager.getConnection(url, user, pass);
PreparedStatement ps = con.prepareStatement(sql)) {
ps.setInt(1, id);
ps.executeUpdate();
System.out.println("Student deleted");
} catch (Exception e) {
e.printStackTrace();
}
}
}