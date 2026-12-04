//I changed my mind about doing inheritance. I overheard
//you talking to Jared during office hours and I see now how
//I will have an easier time chaining commands if everyone is
//a user and seperated down by customer and admin.

import java.util.ArrayList;

abstract public class User {
    private String name;
    private String username;
    private String password;

    static private ArrayList<Equipment> allEquipment = new ArrayList<Equipment>();
    static private ArrayList<User> allUsers = new ArrayList<User>();

    public User() {
        System.out.println("general user created");
    }

    public User(String name) {
        setName(name);
    }

    public void setName(String name) {
        this.name = name;
    }


}
