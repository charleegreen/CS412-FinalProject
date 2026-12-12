import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;

public class Checkout {
    private Customer customer;
    private Equipment equipment;
    private Date checkoutDate;
    private Date ReturnDate;


    private ArrayList<Checkout> allcheckouts = new ArrayList<Checkout>();

    public Checkout() {System.out.println("basic checkout made");}

    public Checkout(Customer customer, Equipment equipment, Date checkoutDate, Date returnDate) {
        setCustomer(customer);
        setEquipment(equipment);
        setReturnDate(returnDate);
        setCheckoutDate(checkoutDate);
    }

    public void updateReturn(Equipment e){
        for (Checkout c : allcheckouts) {
            if (c.getEquipment() == e){
                c.setReturnDate(Date.from(LocalDate.now().atStartOfDay(ZoneId.systemDefault()).toInstant()));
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

    public void setAllcheckouts(ArrayList<Checkout> allcheckouts) {
        this.allcheckouts = allcheckouts;
    }


}
