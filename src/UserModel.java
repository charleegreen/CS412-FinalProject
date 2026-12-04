import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;

public class UserModel {
    private static Connection connection;

    public UserModel(){
        try {
            connection = DatabaseConnection.getConnection();
            System.out.println("successful connection");
            
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }
}
