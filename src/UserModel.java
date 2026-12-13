import java.sql.*;
import java.util.ArrayList;

public class UserModel {
    private static Connection connection;


    public UserModel() {
        try {
            connection = DatabaseConnection.getConnection();
            System.out.println("successful connection");

            createEquipment();
            createUser();
            createCheckout();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    private static void createTableIfNotExists(String cmd) {
        try {
            Statement statement = connection.createStatement();
            statement.execute(cmd);
            System.out.println("Table created or already exists");
        } catch (SQLException e) {
            System.out.println("Could not create table");
            throw new RuntimeException(e);
        }
    }

    private static void createUser() {
        String cmd = """
                CREATE TABLE IF NOT EXISTS user(
                user_id INTEGER PRIMARY KEY AUTOINCREMENT,
                name TEXT NOT NULL,
                username TEXT NOT NULL UNIQUE,
                password_hash TEXT NOT NULL,
                role TEXT NOT NULL CHECK(role IN ('ADMIN','CUSTOMER')))
                
                """;
        createTableIfNotExists(cmd);
    }

    private static void createEquipment() {
        String cmd = """
                CREATE TABLE IF NOT EXISTS equipment(
                equipment_id INTEGER PRIMARY KEY AUTOINCREMENT,
                name TEXT NOT NULL,
                available BOOLEAN DEFAULT TRUE)
                """;
        createTableIfNotExists(cmd);

    }

    private static void createCheckout() {
        String cmd = """
                CREATE TABLE IF NOT EXISTS checkout(
                checkout_id INTEGER PRIMARY KEY AUTOINCREMENT,
                equipment_id INT,
                user_id INT,
                checkout_date DATE NOT NULL,
                return_date DATE NOT NULL,
                returned BOOLEAN DEFAULT FALSE,
                FOREIGN KEY (user_id) REFERENCES user(user_id),
                FOREIGN KEY (equipment_id) REFERENCES equipment(equipment_id))
                """;
        createTableIfNotExists(cmd);
    }

    public static void insertUser(User u) {
        String cmdInsert = "INSERT INTO user (name, username, password_hash, role) VALUES(?,?,?,?);";


        try {
            PreparedStatement preparedStatement = connection.prepareStatement(cmdInsert, Statement.RETURN_GENERATED_KEYS);
            u.prepareInsertStatement(preparedStatement);
            preparedStatement.executeUpdate();

            ResultSet keys = preparedStatement.getGeneratedKeys();
            if (keys.next()) {
                u.setId(keys.getInt(1));
            }
            System.out.println("inserted a record");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public static void insertEquipment(Equipment e) {
        String cmdInsert = "INSERT INTO equipment (name, available) VALUES(?,?);";


        try {
            PreparedStatement preparedStatement = connection.prepareStatement(cmdInsert, Statement.RETURN_GENERATED_KEYS);
            e.prepareInsertStatement(preparedStatement);
            preparedStatement.executeUpdate();

            ResultSet keys = preparedStatement.getGeneratedKeys();
            if (keys.next()) {
                e.setId(keys.getInt(1));
            }
            System.out.println("inserted a record");
        } catch (SQLException ex) {
            throw new RuntimeException(ex);
        }
    }

    public static void insertCheckout(Checkout c) {
        String cmdInsert = "INSERT INTO checkout (user_id, equipment_id, checkout_date, return_date, returned) VALUES(?,?,?,?,?);";


        try {
            PreparedStatement preparedStatement = connection.prepareStatement(cmdInsert);
            c.prepareInsertStatement(preparedStatement);
            preparedStatement.executeUpdate();
            System.out.println("inserted a record");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }
}