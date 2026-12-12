import java.util.ArrayList;

public class Customer extends User {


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

    public void checkOutEquipment(Equipment e){
        Checkout checkout = new Checkout(this, e);
        Equipment equipment = new Equipment();
        equipment.changeAvailability(e);
    }
}
