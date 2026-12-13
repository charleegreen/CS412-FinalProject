//I changed my mind about doing inheritance. I overheard
//you talking to Jared during office hours and I see now how
//I will have an easier time chaining commands if everyone is
//a user and seperated down by customer and admin.

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

abstract public class User {
    private String name;
    private String username;
    private String password;
    private int id;



    public User() {
        System.out.println("general user created");
    }

    public User(String name, String username, String password) {
        System.out.println("Full User Created");
        setName(name);
        setPassword(password);
        setUsername(username);
    }

    public void setName(String name) {
        if(name != null && !name.isBlank()) {
        this.name = name;
    }else {
            System.out.println("Empty Name");
        }}

    public void setUsername(String username) {
        if (username != null && !username.isBlank()) {
            this.username = username;
        }else { System.out.println("Empty username");
        }

    }

    public void setPassword(String password) {
       if (password != null && !password.isBlank()) {
           this.password = password;
       } else { System.out.println("Empty Password");}

    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    abstract ArrayList<Equipment> viewEquipment();

    abstract String getRole();

    public  void prepareInsertStatement(PreparedStatement ps) throws SQLException {
        ps.setString(1,getName());
        ps.setString(2, getUsername());
        ps.setString(3, getPassword());
        ps.setString(4,getRole());
    };

}
