import java.util.ArrayList;

public class Equipment {
    private String name;
    private boolean available;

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

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

}
