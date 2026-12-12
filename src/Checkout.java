import java.util.ArrayList;

public class Checkout {
    private Customer customer;
    private Equipment equipment;

    private ArrayList<Checkout> allcheckouts = new ArrayList<Checkout>();

    public Checkout() {System.out.println("basic checkout made");}

    public Checkout(Customer customer, Equipment equipment) {
        setCustomer(customer);
        setEquipment(equipment);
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

    public ArrayList<Checkout> getAllcheckouts() {
        return allcheckouts;
    }

    public void setAllcheckouts(ArrayList<Checkout> allcheckouts) {
        this.allcheckouts = allcheckouts;
    }
}
