import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class Doctor {

    private Connection connection;



    public Doctor(Connection connection, Scanner scanner) {
        this.connection = connection;

    }


    public void VeiwDoctors() {
        String query = "select * from doctors";

        try {
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            ResultSet resultset = preparedStatement.executeQuery();
            System.out.println("Doctors: ");
            System.out.println("+-------------+----------------+-------+------------+");
            System.out.println("| Doctors ID  |  Name          |  Specialization    |");
            System.out.println("+-------------+----------------+-------+------------+");
            while (resultset.next()) {
                int Id = resultset.getInt("Id");
                String name = resultset.getString("Name");
                int Specialization = resultset.getInt("Specialization");

                System.out.printf("| %-13s|%-16s|%-21s|\n", Id, name, Specialization);
                System.out.println("+-------------+----------------+-------+------------+");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public boolean getDoctorById(int id) {
        String query = "SELECT * FROM Doctors WHERE id=?";

        try {
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setInt(1, id);
            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                String name = resultSet.getString("name");
                int age = resultSet.getInt("age");
                String gender = resultSet.getString("gender");

                System.out.println("Patient Details:");
                System.out.println("Name: " + name);
                System.out.println("Age: " + age);
                System.out.println("Gender: " + gender);
                return true;
            } else {
                System.out.println("Patient not found.");
                return false;
            }

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
