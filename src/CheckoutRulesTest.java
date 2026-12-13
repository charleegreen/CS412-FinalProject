import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;


class CheckoutRulesTest {

    private Customer alex;
    private Customer jordan;
    private Equipment bike;
    private Equipment kayak;
    private Date nextWeek;
    private Date yesterday;

    @BeforeEach
    void setUp() {
        Equipment.setAllEquipment(new ArrayList<>());
        new Checkout().getAllcheckouts().clear();

        alex = new Customer("Alex", "alex1", "pw");
        jordan = new Customer("Jordan", "jordan1", "pw");

        bike = new Equipment("Bike", true);
        kayak = new Equipment("Kayak", false);
        bike.getAllEquipment().add(bike);
        bike.getAllEquipment().add(kayak);

        nextWeek = daysFromToday(7);
        yesterday = daysFromToday(-1);
    }

    private Date daysFromToday(int days) {
        return Date.from(LocalDate.now().plusDays(days)
                .atStartOfDay(ZoneId.systemDefault()).toInstant());
    }

    private void attempt(Runnable action) {
        try {
            action.run();
        } catch (IllegalArgumentException | IllegalStateException refused) {

        }
    }

    private int checkoutCount() {
        return new Checkout().getAllcheckouts().size();
    }


    @Test
    @DisplayName("Checkout: a valid checkout still works")
    void validCheckoutWorks() {
        alex.checkOutEquipment(bike, nextWeek);

        assertFalse(bike.isAvailable());
        assertEquals(1, checkoutCount());
    }

    @Test
    @DisplayName("Checkout: can't check out equipment that's unavailable")
    void cantCheckOutUnavailable() {
        attempt(() -> alex.checkOutEquipment(kayak, nextWeek));

        assertFalse(kayak.isAvailable());
        assertEquals(0, checkoutCount());
    }

    @Test
    @DisplayName("Checkout: a second customer can't check out an item someone already has")
    void cantCheckOutSomeoneElsesItem() {
        alex.checkOutEquipment(bike, nextWeek);

        attempt(() -> jordan.checkOutEquipment(bike, nextWeek));

        assertFalse(bike.isAvailable());
        assertEquals(1, checkoutCount());
        assertTrue(jordan.viewCheckoutHistory().isEmpty());
    }

    @Test
    @DisplayName("Checkout: the same customer can't check out the same item twice")
    void cantCheckOutTwice() {
        alex.checkOutEquipment(bike, nextWeek);

        attempt(() -> alex.checkOutEquipment(bike, nextWeek));

        assertFalse(bike.isAvailable());
        assertEquals(1, checkoutCount());
    }

    @Test
    @DisplayName("Checkout: can't check out equipment that isn't in the system")
    void cantCheckOutUnknownEquipment() {
        Equipment ghost = new Equipment("Ghost", true);   // never added to the list

        attempt(() -> alex.checkOutEquipment(ghost, nextWeek));

        assertEquals(0, checkoutCount());
    }

    @Test
    @DisplayName("Checkout: checking out null equipment is refused without crashing")
    void cantCheckOutNull() {
        attempt(() -> alex.checkOutEquipment(null, nextWeek));

        assertEquals(0, checkoutCount());
    }

    @Test
    @DisplayName("Checkout: a missing (null) return date is refused")
    void cantCheckOutWithoutReturnDate() {
        attempt(() -> alex.checkOutEquipment(bike, null));

        assertTrue(bike.isAvailable());
        assertEquals(0, checkoutCount());
    }

    @Test
    @DisplayName("Checkout: a return date in the past is refused")
    void cantCheckOutWithPastReturnDate() {
        attempt(() -> alex.checkOutEquipment(bike, yesterday));

        assertTrue(bike.isAvailable());
        assertEquals(0, checkoutCount());
    }


    @Test
    @DisplayName("Return: a valid return still works")
    void validReturnWorks() {
        alex.checkOutEquipment(bike, nextWeek);

        alex.returnEquipment(bike);

        assertTrue(bike.isAvailable());
    }

    @Test
    @DisplayName("Return: returning something that was never checked out changes nothing")
    void cantReturnNeverCheckedOut() {
        attempt(() -> alex.returnEquipment(bike));

        assertTrue(bike.isAvailable());
        assertEquals(0, checkoutCount());
    }

    @Test
    @DisplayName("Return: a customer can't return an item someone else checked out")
    void cantReturnSomeoneElsesItem() {
        alex.checkOutEquipment(bike, nextWeek);

        attempt(() -> jordan.returnEquipment(bike));

        assertFalse(bike.isAvailable());
    }

    @Test
    @DisplayName("Return: the real borrower can still return it after someone else tried")
    void ownerCanReturnAfterBadAttempt() {
        alex.checkOutEquipment(bike, nextWeek);
        attempt(() -> jordan.returnEquipment(bike));

        alex.returnEquipment(bike);

        assertTrue(bike.isAvailable());
    }

    @Test
    @DisplayName("Return: returning the same item twice doesn't change anything the second time")
    void cantReturnTwice() {
        alex.checkOutEquipment(bike, nextWeek);
        alex.returnEquipment(bike);

        attempt(() -> alex.returnEquipment(bike));

        assertTrue(bike.isAvailable());
        assertEquals(1, checkoutCount());
    }

    @Test
    @DisplayName("Return: returning null is refused without crashing")
    void cantReturnNull() {
        alex.checkOutEquipment(bike, nextWeek);

        attempt(() -> alex.returnEquipment(null));

        assertFalse(bike.isAvailable());
    }

    @Test
    @DisplayName("Return: after a return, someone else can check the item out")
    void canCheckOutAgainAfterReturn() {
        alex.checkOutEquipment(bike, nextWeek);
        alex.returnEquipment(bike);

        jordan.checkOutEquipment(bike, nextWeek);

        assertFalse(bike.isAvailable());
        assertEquals(1, jordan.viewCheckoutHistory().size());
    }
}