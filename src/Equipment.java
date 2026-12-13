import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class Equipment {
    private String name;
    private boolean available;
    private int id;

    static private ArrayList<Equipment> allEquipment = new ArrayList<Equipment>();

    public Equipment(){
        System.out.println("Basic equipment created");
    }

    public Equipment(String name, boolean available){
        setName(name);
        setAvailable(available);
    }


    public static void setAllEquipment(ArrayList<Equipment> allEquipment) {
        Equipment.allEquipment = allEquipment;
    }

    public ArrayList<Equipment> getAllEquipment() {
        return allEquipment;
    }

    public void RemoveEquipment(Equipment e){
        allEquipment.remove(e);
    }

    public void changeAvailability(Equipment e){
        for (Equipment eq : allEquipment) {
            if (eq == e) {
                if (e.isAvailable() == true){
                    e.setAvailable(false);
                } else { e.setAvailable(true);}
            } else { System.out.println("Equipment does not exist yet");}
        }
    }


    public String getName() {
        return name;
    }

    public void setName(String name) {
       if (name != null && !name.isBlank()) { this.name = name;
    } else {
           System.out.println("Empty Equipment Name");
       }}

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public void prepareInsertStatement(PreparedStatement ps) throws SQLException {
        ps.setString(1, getName());
        ps.setBoolean(2, isAvailable());
    }
}
