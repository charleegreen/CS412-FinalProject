import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.function.Function;


import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class UserModel {
    private static Connection connection;
    private static Map<String, Function<ResultSet, User>> userCreate = new HashMap<>();

    private static final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();


    public UserModel() {
        try {
            connection = DatabaseConnection.getConnection();
            System.out.println("successful connection");

            createEquipment();
            createUser();
            createCheckout();

            userCreate.put("customer", UserModel::customerResultSet);
            userCreate.put("admin", UserModel::adminResultSet);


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
            u.setPassword(encoder.encode(u.getPassword()));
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
            PreparedStatement preparedStatement = connection.prepareStatement(cmdInsert, Statement.RETURN_GENERATED_KEYS);
            c.prepareInsertStatement(preparedStatement);
            preparedStatement.executeUpdate();
            ResultSet keys = preparedStatement.getGeneratedKeys();
            if (keys.next()) {
                c.setId(keys.getInt(1));
            }
            System.out.println("inserted a record");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    private static void deleteCheckout(Equipment e) {
        String cmdInsert = "DELETE FROM checkout WHERE equipment_id = ? ";

        PreparedStatement preparedStatement = null;
        try {
            preparedStatement = connection.prepareStatement(cmdInsert);
            preparedStatement.setInt(1,e.getId());
            preparedStatement.executeUpdate();
            System.out.println("deleted checkouts for an equipment");
        } catch (SQLException ex) {
            throw new RuntimeException(ex);
        }
    }

    public static void deleteEquipment(Equipment e) {
        deleteCheckout(e);
        String cmdInsert= "DELETE FROM equipment WHERE equipment_id = ?";

        PreparedStatement preparedStatement = null;
        try {
            preparedStatement = connection.prepareStatement(cmdInsert);
            preparedStatement.setInt(1,e.getId());
            preparedStatement.executeUpdate();
            System.out.println("deleted an equipment");
        } catch (SQLException ex) {
            throw new RuntimeException(ex);
        }

    }

    public static void updateEquipment(Equipment e){
        String cmdUpdate = "UPDATE equipment SET name = ?, available = ? WHERE equipment_id = ?";

        try {
            PreparedStatement preparedStatement = connection.prepareStatement(cmdUpdate);
            preparedStatement.setString(1, e.getName());
            preparedStatement.setBoolean(2,e.isAvailable());
            preparedStatement.setInt(3, e.getId());
            preparedStatement.executeUpdate();
            System.out.println("updated equipment");
        } catch (SQLException ex) {
            throw new RuntimeException(ex);
        }

    }

    public static void updateCheckout(Checkout c) {
        String cmdUpdate = "UPDATE checkout SET returned = ?, return_date = ? WHERE checkout_id = ?";

        try {
            PreparedStatement preparedStatement = connection.prepareStatement(cmdUpdate);
            preparedStatement.setBoolean(1, c.isReturned());
            preparedStatement.setDate(2, new java.sql.Date(c.getReturnDate().getTime()));
            preparedStatement.setInt(3, c.getId());
            preparedStatement.executeUpdate();
            System.out.println("updated checkout");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    public static ArrayList<User> getAllUsers(){
        ArrayList<User> users = new ArrayList<>();
        String cmdSelect = "SELECT name, username, password_hash, role, user_id FROM user";

        try {
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(cmdSelect);

            while (resultSet.next()) {
                String role = resultSet.getString("role").toLowerCase();
                User u = userCreate.get(role).apply(resultSet);
                users.add(u);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return users;
    }

    public static ArrayList<Equipment> getAllEquipment(){
        ArrayList<Equipment> equipment = new ArrayList<>();
        String cmdSelect = "SELECT name, available, equipment_id FROM equipment";

        try {
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(cmdSelect);

            while (resultSet.next()) {
                equipment.add(equipmentResultSet(resultSet));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return equipment;
    }

    public static ArrayList<Checkout> getAllCheckouts(ArrayList<User> users, ArrayList<Equipment> equipment){
        Map<Integer, Customer> customersById = new HashMap<>();
        for (User u : users){
            if ( u instanceof Customer){
                customersById.put(u.getId(), (Customer) u);
            }
        }
        Map<Integer, Equipment> equipmentById = new HashMap<>();
        for (Equipment e : equipment) {
            equipmentById.put(e.getId(), e);
        }

        ArrayList<Checkout> checkouts = new ArrayList<>();
        String cmdSelect = "SELECT user_id, equipment_id, checkout_id, checkout_date, return_date, returned FROM checkout";

        Statement statement = null;
        try {
            statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(cmdSelect);

            while (resultSet.next()) {
                checkouts.add(checkoutResultSet(resultSet, customersById, equipmentById));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return checkouts;
    }
    private static Customer customerResultSet(ResultSet rs) {
        try {
             Customer c = new Customer(
                    rs.getString("name"),
                    rs.getString("username"),
                    rs.getString("password_hash")
            );
            c.setId(rs.getInt("user_id"));
            return c;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    public static Admin adminResultSet(ResultSet rs) {
        try {
            Admin a =  new Admin(
                    rs.getString("name"),
                    rs.getString("username"),
                    rs.getString("password_hash")
            );
            a.setId(rs.getInt("user_id"));
            return a;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public static Equipment equipmentResultSet(ResultSet rs) {
        try {
            Equipment e = new Equipment(
                    rs.getString("name"),
                    rs.getBoolean("available")
            );
            e.setId(rs.getInt("equipment_id"));
            return e;
        } catch (SQLException ex) {
            throw new RuntimeException(ex);
        }
    }

    public static Checkout checkoutResultSet(ResultSet rs, Map<Integer, Customer> customersById, Map<Integer, Equipment> equipmentById) {

        try {
            Checkout c = new Checkout();
            c.setId(rs.getInt("checkout_id"));
            c.setCustomer(customersById.get(rs.getInt("user_id")));
            c.setEquipment(equipmentById.get(rs.getInt("equipment_id")));
            c.setCheckoutDate(rs.getDate("checkout_date"));
            c.setReturnDate(rs.getDate("return_date"));
            c.setReturned(rs.getBoolean("returned"));
            return c;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }}

        public static User authenticate (String username, String password) {
        User user = findUser(username);

        if (user!= null && encoder.matches(password, user.getPassword())){
            return user;
        }
        return null;

        }

        private static User findUser(String username) {
        String find = """
                SELECT user_id, name,username, password_hash, role FROM user WHERE username = ?""";

            try {
                PreparedStatement preparedStatement = connection.prepareStatement(find);
                preparedStatement.setString(1, username);

                ResultSet resultSet = preparedStatement.executeQuery();
                if (resultSet.next()) {
                    String role = resultSet.getString("role").toLowerCase();
                    return userCreate.get(role).apply(resultSet);
                }
            } catch (SQLException e) {
                throw new RuntimeException("Could not look up user",e);
            }
            return null;

        }






}