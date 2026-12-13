import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;

public class Checkout {
    private Customer customer;
    private Equipment equipment;
    private Date checkoutDate;
    private Date ReturnDate;
    private boolean returned;
    private int id;


    static private ArrayList<Checkout> allcheckouts = new ArrayList<Checkout>();

    public Checkout() {System.out.println("basic checkout made");}

    public Checkout(Customer customer, Equipment equipment,Date returnDate) {
        setCustomer(customer);
        setEquipment(equipment);
        setReturnDate(returnDate);
        setReturned(false);
        setCheckoutDate(Date.from(LocalDate.now().atStartOfDay(ZoneId.systemDefault()).toInstant()));
        if (customer != null && equipment != null) {
        registerCheckout(this);}
    }

    public void registerCheckout(Checkout c) {
        Equipment e = new Equipment();
        allcheckouts.add(c);
        c.getEquipment().setAvailable(false);

    }

    public void updateReturn(Checkout c){
                c.setReturnDate(Date.from(LocalDate.now().atStartOfDay(ZoneId.systemDefault()).toInstant()));
                c.setReturned(true);
    }

    public void ReturnedEquipment(Equipment e) {
        Equipment eq = new Equipment();
        Date now = Date.from(LocalDate.now().atStartOfDay(ZoneId.systemDefault()).toInstant());

        for (Checkout c : allcheckouts) {
            if (c.equipment == e && !c.returned) {
                updateReturn(c);
                c.getEquipment().setAvailable(true);
            }
        }
    }

    public ArrayList<Checkout> individualCustomerHistory(Customer c){
        ArrayList<Checkout> individual = new ArrayList<Checkout>();
        for (Checkout check : allcheckouts) {
            if (check.getCustomer() == c) {
                individual.add(check);
            }
        }
        return individual;
    }

    public Customer getCustomer() {
        return customer;
    }

    public boolean isReturned() {
        return returned;
    }

    public void setCustomer(Customer customer) {
        if(customer != null && customer.getName() != null && !customer.getName().isBlank()) {
            this.customer = customer;
        } else {System.out.println("Empty customer, use detailed instance");}
    }

    public Date getReturnDate() {
        return ReturnDate;
    }

    public Date getCheckoutDate() {
        return checkoutDate;
    }

    public Equipment getEquipment() {
        return equipment;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setEquipment(Equipment equipment) {
        if (equipment != null && equipment.getName() != null && !equipment.getName().isBlank()) {
        this.equipment = equipment;
    }else {System.out.println("Empty Equipment, use detailed instance");}}

    public void setReturned(boolean returned) {
        this.returned = returned;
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

    public void prepareInsertStatement(PreparedStatement ps) throws SQLException {
        ps.setInt(1, getCustomer().getId());
        ps.setInt(2, getEquipment().getId());
        ps.setDate(3, (new java.sql.Date(getCheckoutDate().getTime())));
        ps.setDate(4, (new java.sql.Date(getReturnDate().getTime())));
        ps.setBoolean(5, isReturned());
    }
}
