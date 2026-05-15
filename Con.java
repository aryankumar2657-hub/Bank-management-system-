package bank.management.system;
import java.sql.*;

public class Con {
    Connection connection;
    Statement statement;

    public Con(){

        try{
            connection  = DriverManager.getConnection("jdbc:mysql:///banksystem","root","Aryan6209@");
             statement=connection.createStatement();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
