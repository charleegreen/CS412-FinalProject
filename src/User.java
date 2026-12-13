//I changed my mind about doing inheritance. I overheard
//you talking to Jared during office hours and I see now how
//I will have an easier time chaining commands if everyone is
//a user and seperated down by customer and admin.

import java.util.ArrayList;

abstract public class User {
    private String name;
    private String username;
    private String password;


    static private ArrayList<User> allUsers = new ArrayList<User>();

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
        this.username = username;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getName() {
        return name;
    }

    abstract ArrayList<Equipment> viewEquipment();

}
