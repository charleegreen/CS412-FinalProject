import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;

class CheckoutTest {

    private Customer customer;
    private Equipment bike;
    private Equipment kayak;

    @BeforeEach
    void setUp() {
        // Both lists are static, so reset both before every test.
        Equipment.setAllEquipment(new ArrayList<>());
        new Checkout().getAllcheckouts().clear();

        customer = new Customer();
        bike = new Equipment("Bike", true);
        kayak = new Equipment("Kayak", true);
        bike.getAllEquipment().add(bike);
        bike.getAllEquipment().add(kayak);
    }

    @Test
    @DisplayName("Full constructor stores customer and equipment")
    void constructorStoresFields() {
        Checkout c = new Checkout(customer, bike, new Date());

        assertSame(customer, c.getCustomer());
        assertSame(bike, c.getEquipment());
    }

    @Test
    @DisplayName("Full constructor registers the checkout in the shared list")
    void constructorRegisters() {
        Checkout c = new Checkout(customer, bike, new Date());

        assertEquals(1, c.getAllcheckouts().size());
        assertSame(c, c.getAllcheckouts().get(0));
    }

    @Test
    @DisplayName("Empty constructor does NOT register anything")
    void emptyConstructorDoesNotRegister() {
        new Checkout();
        new Checkout();

        assertTrue(new Checkout().getAllcheckouts().isEmpty());
    }

    @Test
    @DisplayName("Setters replace customer and equipment")
    void settersWork() {
        Checkout c = new Checkout();
        Customer other = new Customer();

        c.setCustomer(other);
        c.setEquipment(kayak);

        assertSame(other, c.getCustomer());
        assertSame(kayak, c.getEquipment());
    }

    @Test
    @DisplayName("Checkout list starts empty after reset")
    void startsEmpty() {
        assertNotNull(new Checkout().getAllcheckouts());
        assertTrue(new Checkout().getAllcheckouts().isEmpty());
    }

    @Test
    @DisplayName("Checkouts made through one object are seen by every object")
    void checkoutListIsShared() {
        new Checkout(customer, bike, new Date());
        new Checkout(customer, kayak, new Date());

        assertEquals(2, new Checkout().getAllcheckouts().size());
    }

    @Test
    @DisplayName("ReturnedEquipment makes the returned item available")
    void returnedEquipmentFreesItem() {
        new Checkout(customer, bike, new Date());

        new Checkout().ReturnedEquipment(bike);

        assertTrue(bike.isAvailable());
    }

    @Test
    @DisplayName("ReturnedEquipment doesn't touch other checked-out items")
    void returnedEquipmentOnlyThatItem() {
        new Checkout(customer, bike, new Date());
        new Checkout(customer, kayak, new Date());

        new Checkout().ReturnedEquipment(bike);

        assertTrue(bike.isAvailable());
        assertFalse(kayak.isAvailable());
    }

    @Test
    @DisplayName("ReturnedEquipment does nothing for an item with no checkout")
    void returnedEquipmentNoCheckout() {
        new Checkout().ReturnedEquipment(bike);

        assertTrue(bike.isAvailable());
    }

    @Test
    @DisplayName("Item with an older, already-returned checkout still ends up available")
    void returnedEquipmentWithHistory() {
        new Checkout(customer, bike, new Date());   // last week's checkout (already returned)
        new Checkout(customer, bike, new Date());   // today's checkout

        new Checkout().ReturnedEquipment(bike);

        assertTrue(bike.isAvailable());
    }
}