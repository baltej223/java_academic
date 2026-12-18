import java.sql.*;

public class Main {

  static void seedDatabase() throws SQLException {
    try (
        Connection con = DriverManager.getConnection(
            "jdbc:sqlite:student.db");
        Statement stmt = con.createStatement();) {
      stmt.executeUpdate("DROP TABLE IF EXISTS students");

      stmt.executeUpdate("""
              CREATE TABLE students (
                  roll INTEGER PRIMARY KEY,
                  name TEXT NOT NULL,
                  branch TEXT,
                  age INTEGER,
                  cgpa REAL
              )
          """);

      stmt.executeUpdate("""
              INSERT INTO students VALUES
                  (1, 'Baltej', 'CSE', 20, 8.14),
                  (2, 'Aman', 'ECE', 21, 7.50),
                  (3, 'Rahul', 'CSE', 20, 9.20),
                  (4, 'Simran', 'ME', 19, 8.70),
                  (5, 'Arjun', 'CSE', 21, 6.80),
                  (6, 'Jasleen', 'ECE', 20, 9.10),
                  (7, 'Karan', 'ME', 22, 7.20),
                  (8, 'Ananya', 'CSE', 19, 9.45),
                  (9, 'Gurkirat', 'ECE', 20, 8.30),
                  (10, 'Rohan', 'CSE', 21, 7.90)
          """);

      System.out.println("Database seeded successfully!");
    }
  }

  static void printNames() {
    try (Connection con = DriverManager.getConnection(
        "jdbc:sqlite:student.db")) {

      System.out.println("Connected successfully!");

      Statement s = con.createStatement();
      ResultSet rs = s.executeQuery("SELECT * FROM students;");

      while (rs.next()) {
        System.out.println(rs.getString(2));
      }

      con.close();

    } catch (SQLException e) {
      e.printStackTrace();
    }

  }

  static void preparedStm() {
    try (Connection con = DriverManager.getConnection(
        "jdbc:sqlite:student.db")) {

      System.out.println("Connected successfully!");

      String query = "select * from students where roll > ? ";
      PreparedStatement s = con.prepareStatement(query);
      s.setInt(1, 3);

      ResultSet rs = s.executeQuery();

      while (rs.next()) {
        System.out.println(rs.getString(2));
      }

      s.setInt(1, 2);
      rs = s.executeQuery();

      while (rs.next()) {
        System.out.println(rs.getString(2));
      }

      con.close();

    } catch (SQLException e) {
      e.printStackTrace();
    }

  }

  static void preparedStmResultSetScrollableExample() {
    try (Connection con = DriverManager.getConnection(
        "jdbc:sqlite:student.db")) {

      System.out.println("Connected successfully!");

      String query = "select * from students where roll > ? ";
      PreparedStatement s = con.prepareStatement(query);
      s.setInt(1, 3);

      ResultSet rs = s.executeQuery();

      while (rs.next()) {
        System.out.println(rs.getString(2));
      }

      con.close();

    } catch (SQLException e) {
      e.printStackTrace();
    }

  }

  public static void main(String[] args) throws Exception {
    seedDatabase();
    printNames();
    preparedStm();
    preparedStmResultSetScrollableExample();

  }
}
