import java.util.ArrayList;

public class Customer extends User {

    public ArrayList<Equipment> viewAvailable() {
        ArrayList<Equipment> available = new ArrayList<Equipment>();
        //create loop to only add equipment to available if
        //available = True


        return available;
    }


    @Override
    ArrayList<Equipment> viewEquipment() {
        Equipment equipment = new Equipment();
        ArrayList<Equipment> available = new ArrayList<Equipment>();
        ArrayList<Equipment> all = equipment.getAllEquipment();
        for (Equipment e : all){
            if(e.isAvailable() == true){
                available.add(e);
            }
        }
        return available;
    }
}
