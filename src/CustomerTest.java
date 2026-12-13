import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;

class CustomerTest {

    private Customer customer;
    private Equipment bike;
    private Equipment kayak;
    private Date nextWeek;

    @BeforeEach
    void setUp() {
        Equipment.setAllEquipment(new ArrayList<>());
        new Checkout().getAllcheckouts().clear();

        customer = new Customer("Taylor", "username", "password");
        bike = new Equipment("Bike", true);
        kayak = new Equipment("Kayak", false);
        bike.getAllEquipment().add(bike);
        bike.getAllEquipment().add(kayak);

        nextWeek = Date.from(LocalDate.now().plusDays(7)
                .atStartOfDay(ZoneId.systemDefault()).toInstant());
    }

    @Test
    @DisplayName("Customer only sees available equipment")
    void viewEquipmentOnlyAvailable() {
        ArrayList<Equipment> seen = customer.viewEquipment();

        assertTrue(seen.contains(bike));
        assertFalse(seen.contains(kayak));
        assertEquals(1, seen.size());
    }

    @Test
    @DisplayName("viewEquipment returns an empty list when nothing is available")
    void viewEquipmentNothingAvailable() {
        bike.setAvailable(false);

        assertTrue(customer.viewEquipment().isEmpty());
    }

    @Test
    @DisplayName("viewEquipment doesn't remove anything from the master list")
    void viewEquipmentDoesNotModifyMaster() {
        customer.viewEquipment();

        assertEquals(2, bike.getAllEquipment().size());
    }

    @Test
    @DisplayName("Checking out equipment makes it unavailable")
    void checkOutMakesUnavailable() {
        customer.checkOutEquipment(bike, nextWeek);

        assertFalse(bike.isAvailable());
    }

    @Test
    @DisplayName("Checked-out equipment disappears from the customer's view")
    void checkedOutNotVisible() {
        customer.checkOutEquipment(bike, nextWeek);

        assertFalse(customer.viewEquipment().contains(bike));
    }

    @Test
    @DisplayName("Checking out saves a Checkout with this customer and item")
    void checkOutIsRecorded() {
        customer.checkOutEquipment(bike, nextWeek);

        ArrayList<Checkout> all = new Checkout().getAllcheckouts();
        assertEquals(1, all.size());
        assertSame(customer, all.get(0).getCustomer());
        assertSame(bike, all.get(0).getEquipment());
    }

    @Test
    @DisplayName("Returning equipment makes it available again")
    void returnMakesAvailable() {
        customer.checkOutEquipment(bike, nextWeek);
        customer.returnEquipment(bike);

        assertTrue(bike.isAvailable());
    }

    @Test
    @DisplayName("Returned equipment shows up in the customer's view again")
    void returnedIsVisibleAgain() {
        customer.checkOutEquipment(bike, nextWeek);
        customer.returnEquipment(bike);

        assertTrue(customer.viewEquipment().contains(bike));
    }

    @Test
    @DisplayName("Check out, return, check out, return: still available at the end")
    void checkOutTwice() {
        customer.checkOutEquipment(bike, nextWeek);
        customer.returnEquipment(bike);
        customer.checkOutEquipment(bike, nextWeek);
        customer.returnEquipment(bike);

        assertTrue(bike.isAvailable());
    }

    @Test
    @DisplayName("Returning something you never checked out changes nothing")
    void returnWithoutCheckout() {
        customer.returnEquipment(kayak);

        assertFalse(kayak.isAvailable());
    }
}