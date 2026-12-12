import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;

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

    public void checkOutEquipment(Equipment e, Date expReturn){
        Date now = Date.from(LocalDate.now().atStartOfDay(ZoneId.systemDefault()).toInstant());
        Checkout checkout = new Checkout(this, e, now, expReturn );
        Equipment equipment = new Equipment();
        equipment.changeAvailability(e);
    }

    public void returnEquipment(Equipment e) {
        Date now = Date.from(LocalDate.now().atStartOfDay(ZoneId.systemDefault()).toInstant());
        Checkout checkout = new Checkout();
        Equipment equipment = new Equipment();
        checkout.updateReturn(e);
    }
}
