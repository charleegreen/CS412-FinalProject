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

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

}
