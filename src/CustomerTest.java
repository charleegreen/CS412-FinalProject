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


    @Test
    @DisplayName("History is empty for a customer who hasn't checked anything out")
    void historyEmpty() {
        ArrayList<Checkout> history = customer.viewCheckoutHistory();

        assertNotNull(history);
        assertTrue(history.isEmpty());
    }

    @Test
    @DisplayName("History shows the customer's own checkouts")
    void historyShowsOwn() {
        Equipment helmet = new Equipment("Helmet", true);
        bike.getAllEquipment().add(helmet);

        customer.checkOutEquipment(bike, nextWeek);
        customer.checkOutEquipment(helmet, nextWeek);

        ArrayList<Checkout> history = customer.viewCheckoutHistory();
        assertEquals(2, history.size());
        for (Checkout c : history) {
            assertSame(customer, c.getCustomer());
        }
    }

    @Test
    @DisplayName("History does NOT show other customers' checkouts")
    void historyHidesOthers() {
        Customer other = new Customer("Jordan", "jordan1", "pw");
        Equipment helmet = new Equipment("Helmet", true);
        bike.getAllEquipment().add(helmet);

        customer.checkOutEquipment(bike, nextWeek);
        other.checkOutEquipment(helmet, nextWeek);

        ArrayList<Checkout> history = customer.viewCheckoutHistory();
        assertEquals(1, history.size());
        assertSame(bike, history.get(0).getEquipment());
    }

    @Test
    @DisplayName("History does NOT show checkouts from a different customer with the same name")
    void historyHidesSameName() {
        Customer twin = new Customer("Taylor", "taylor2", "pw");
        Equipment helmet = new Equipment("Helmet", true);
        bike.getAllEquipment().add(helmet);

        customer.checkOutEquipment(bike, nextWeek);
        twin.checkOutEquipment(helmet, nextWeek);

        assertEquals(1, customer.viewCheckoutHistory().size());
        assertEquals(1, twin.viewCheckoutHistory().size());
    }

    @Test
    @DisplayName("History includes returned checkouts")
    void historyIncludesReturned() {
        customer.checkOutEquipment(bike, nextWeek);
        customer.returnEquipment(bike);
        customer.checkOutEquipment(bike, nextWeek);

        assertEquals(2, customer.viewCheckoutHistory().size());
    }

    @Test
    @DisplayName("Changing the history list doesn't change the real checkout list")
    void historyIsCopy() {
        customer.checkOutEquipment(bike, nextWeek);

        customer.viewCheckoutHistory().clear();

        assertEquals(1, customer.viewCheckoutHistory().size());
        assertEquals(1, new Checkout().getAllcheckouts().size());
    }
}