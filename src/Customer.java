import java.sql.PreparedStatement;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;

public class Customer extends User {

    public Customer(){
        System.out.println("basic customer");
    }

    public Customer(String name, String username, String password) {
        super(name, username, password);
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

    @Override
    String getRole() {
        return "CUSTOMER";
    }

    public void checkOutEquipment(Equipment e, Date expReturn){
        if (e != null && e.getAllEquipment().contains(e) &&
                e.isAvailable() && expReturn != null &&
                !expReturn.before(Date.from(LocalDate.now().atStartOfDay(ZoneId.systemDefault()).toInstant()))) {
            Checkout checkout = new Checkout(this, e, expReturn);
        }
    }

    public void returnEquipment(Equipment e) {
        Checkout checkout = new Checkout();
        ArrayList<Checkout> personal = checkout.individualCustomerHistory(this);
        for (Checkout c : personal) {
            if (c.getEquipment() == e && !c.isReturned()) {
                c.updateReturn(c);
                c.getEquipment().setAvailable(true);
            }
    }}

    public ArrayList<Checkout> viewCheckoutHistory() {
        Checkout c = new Checkout();
        return c.individualCustomerHistory(this);
    }


}
