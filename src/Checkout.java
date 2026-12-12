import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;

public class Checkout {
    private Customer customer;
    private Equipment equipment;
    private Date checkoutDate;
    private Date ReturnDate;


    static private ArrayList<Checkout> allcheckouts = new ArrayList<Checkout>();

    public Checkout() {System.out.println("basic checkout made");}

    public Checkout(Customer customer, Equipment equipment,Date returnDate) {
        setCustomer(customer);
        setEquipment(equipment);
        setReturnDate(returnDate);
        setCheckoutDate(Date.from(LocalDate.now().atStartOfDay(ZoneId.systemDefault()).toInstant()));
        registerCheckout(this);
    }

    public void registerCheckout(Checkout c) {
        Equipment e = new Equipment();
        allcheckouts.add(c);
        e.changeAvailability(c.equipment);

    }

    public void updateReturn(Checkout c){
                c.setReturnDate(Date.from(LocalDate.now().atStartOfDay(ZoneId.systemDefault()).toInstant()));
    }

    public void ReturnedEquipment(Equipment e) {
        Equipment eq = new Equipment();
        Date now = Date.from(LocalDate.now().atStartOfDay(ZoneId.systemDefault()).toInstant());
        for (Checkout c : allcheckouts) {
            if (c.equipment == e) {
                updateReturn(c);
                eq.changeAvailability(e);
            }
        }
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public Equipment getEquipment() {
        return equipment;
    }

    public void setEquipment(Equipment equipment) {
        this.equipment = equipment;
    }

    public void setCheckoutDate(Date checkoutDate) {
        this.checkoutDate = checkoutDate;
    }

    public void setReturnDate(Date returnDate) {
        ReturnDate = returnDate;
    }

    public ArrayList<Checkout> getAllcheckouts() {
        return allcheckouts;
    }

}
