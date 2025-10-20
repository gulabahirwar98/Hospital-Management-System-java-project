package HospitalManagementSystem;
import javax.xml.namespace.QName;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

class Patient {

    private Connection connection;

    private Scanner scanner;

    public Patient(Connection connection, Scanner scanner) {
        this.connection = connection;
        this.scanner = scanner;
    }

    public void addpatient() {
        System.out.print("Enter patient name :");
        String Name = scanner.next();
        System.out.print("Enter patient age :");
        int age = scanner.nextInt();
        System.out.print("Enter patient gender :");
        String gender = scanner.next();


        try {
            String query = "INSERT INTO patient(name,age,gender) VALUES(?,?,?)";
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setString(1, Name);
            preparedStatement.setInt(2, age);
            preparedStatement.setString(3, gender);
            int effectedRows = preparedStatement.executeUpdate();
            if (effectedRows > 0) {
                System.out.println("Patient Added Successfully");
            } else {
                System.out.println("Failed to add   patient");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


    public void VeiwPatients() {
        String query = "select * from patients";

        try {
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            ResultSet resultset = preparedStatement.executeQuery();
            System.out.println("patients: ");
            System.out.println("+-------------+----------------+-------+------------+");
            System.out.println("| patient ID  |  Name          | Age   | Gender     |");
            System.out.println("+-------------+----------------+-------+------------+");
            while (resultset.next()) {
                int Id = resultset.getInt("Id");
                String name = resultset.getString("Name");
                int Age = resultset.getInt("Age");
                String Gender = resultset.getString("Gender");
                System.out.printf("| %-13s|%-16s|%-7|%-12|\n",Id,name,Age,Gender);
                System.out.println("+-------------+----------------+-------+------------+");

            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public boolean getPatientById(int id) {
        String query = "SELECT * FROM patient WHERE id=?";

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

            }catch(SQLException e){
                e.printStackTrace();
                return false;
            }




    }
}

