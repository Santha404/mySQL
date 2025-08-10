//This Java program connects to MySQL and inserts the given data//

import java.sql.*;

public class InsertEmployeeData {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/testdb"; // Change DB name
        String user = "root"; // Change MySQL username
        String password = "root"; // Change MySQL password

        String insertSQL = "INSERT INTO Employee (empcode, empname, empage, esalary) VALUES (?, ?, ?, ?)";

        int[][] employees = {
            {101, 25, 10000},
            {102, 30, 20000},
            {103, 20, 40000},
            {104, 40, 80000},
            {105, 25, 90000}
        };
        String[] names = {"Jenny", "Jacky", "Joe", "John", "Shameer"};

        try (Connection con = DriverManager.getConnection(url, user, password);
             PreparedStatement ps = con.prepareStatement(insertSQL)) {

            for (int i = 0; i < employees.length; i++) {
                ps.setInt(1, employees[i][0]);
                ps.setString(2, names[i]);
                ps.setInt(3, employees[i][1]);
                ps.setInt(4, employees[i][2]);
                ps.executeUpdate();
            }

            System.out.println("Records inserted successfully!");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
