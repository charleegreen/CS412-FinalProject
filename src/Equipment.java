import java.util.ArrayList;

public class Equipment {
    private String name;
    private boolean available;

    static private ArrayList<Equipment> allEquipment = new ArrayList<Equipment>();



    public static ArrayList<Equipment> getAllEquipment() {
        return allEquipment;
    }

    public static void setAllEquipment(ArrayList<Equipment> allEquipment) {
        Equipment.allEquipment = allEquipment;
    }
}
