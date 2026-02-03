package bank_management;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class User {

    private Connection connection;
    private Scanner scanner;

    public User(Connection connection,Scanner scanner) {
        this.scanner = scanner;
        this.connection = connection;
    }

    public void register(){
        scanner.nextLine();
        System.out.println("Enter Your Full name: ");
        String full_name=scanner.nextLine();
        System.out.println("Enter Your EmailId : ");
        String email_id = scanner.nextLine();
        System.out.println("enter Your Password : ");
        String password=scanner.nextLine();

        if(user_exist(email_id)){
            System.out.println("User Already Exist with this Email Id : ");
            return;
        }
        String register_Query="INSERT INTO User(full_name,email,password) VALUES (?,?,?)";
        try{
            PreparedStatement preparedStatement=connection.prepareStatement(register_Query);
                preparedStatement.setString(1,full_name);
                preparedStatement.setString(2,email_id);
                preparedStatement.setString(3,password);

                int affectedRows=preparedStatement.executeUpdate();

                if(affectedRows>0){
                    System.out.println("User Registered Successfully");
                }
                else{
                    System.out.println("Registration Failed");
                }
        }catch (SQLException e){
            e.printStackTrace();
        }
    }

    public String login(){
        scanner.nextLine();
        System.out.println("Enter Your Email : ");
        String email_id= scanner.nextLine();
        System.out.println("Enter Password : ");
        String password=scanner.nextLine();

        String login_Query="Select * from user where email = ? AND password=?";
        try {
            PreparedStatement preparedStatement = connection.prepareStatement(login_Query);
            preparedStatement.setString(1,email_id);
            preparedStatement.setString(2,password);

            ResultSet resultSet= preparedStatement.executeQuery();
            if(resultSet.next()){
                return email_id;
            }
            else{
                return null;
            }
        }
        catch (SQLException e){
            e.printStackTrace();
        }
        return null;
    }

    public boolean user_exist(String Email){
        String query = "SELECT * FROM user WHERE email = ?";

        try {
            PreparedStatement preparedStatement= connection.prepareStatement(query);
            preparedStatement.setString(1,Email);
            ResultSet resultSet=preparedStatement.executeQuery();
            if(resultSet.next()){
                return true;
            }
            else{
                return false;
            }
        }catch(SQLException e){
            e.printStackTrace();
        }
        return false;
    }
}
