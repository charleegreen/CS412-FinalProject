import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;

class CheckoutTest {

    private Customer customer;
    private Equipment bike;

    @BeforeEach
    void setUp() {
        Equipment.setAllEquipment(new ArrayList<>());
        customer = new Customer();
        bike = new Equipment("Bike", true);
    }

    @Test
    @DisplayName("Full constructor stores customer and equipment")
    void constructorStoresFields() {
        Checkout c = new Checkout(customer, bike, new Date(), new Date());

        assertSame(customer, c.getCustomer());
        assertSame(bike, c.getEquipment());
    }

    @Test
    @DisplayName("Setters replace customer and equipment")
    void settersWork() {
        Checkout c = new Checkout();
        Customer other = new Customer();
        Equipment kayak = new Equipment("Kayak", true);

        c.setCustomer(other);
        c.setEquipment(kayak);

        assertSame(other, c.getCustomer());
        assertSame(kayak, c.getEquipment());
    }

    @Test
    @DisplayName("A new Checkout starts with an empty checkout list")
    void startsEmpty() {
        Checkout c = new Checkout();

        assertNotNull(c.getAllcheckouts());
        assertTrue(c.getAllcheckouts().isEmpty());
    }

    @Test
    @DisplayName("setAllcheckouts replaces the list")
    void setAllCheckouts() {
        Checkout c = new Checkout();
        ArrayList<Checkout> list = new ArrayList<>();
        list.add(new Checkout(customer, bike, new Date(), new Date()));

        c.setAllcheckouts(list);

        assertSame(list, c.getAllcheckouts());
        assertEquals(1, c.getAllcheckouts().size());
    }

    @Test
    @DisplayName("Checkouts made through different objects end up in the same list")
    void checkoutListIsShared() {
        // Customer.returnEquipment makes a brand new Checkout() and calls
        // updateReturn on it, so it only works if every Checkout sees the
        // same list of checkouts.
        Checkout first = new Checkout();
        first.getAllcheckouts().add(new Checkout(customer, bike, new Date(), new Date()));

        Checkout second = new Checkout();

        assertEquals(1, second.getAllcheckouts().size());
    }
}
