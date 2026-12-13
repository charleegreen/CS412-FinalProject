import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;

class ValidationTest {

    private Customer customer;
    private Equipment bike;

    @BeforeEach
    void setUp() {
        Equipment.setAllEquipment(new ArrayList<>());
        new Checkout().getAllcheckouts().clear();

        customer = new Customer();
        customer.setName("Alex");
        bike = new Equipment("Bike", true);
        bike.getAllEquipment().add(bike);
    }


    @Test
    @DisplayName("Equipment: a normal name is accepted")
    void equipmentNameValid() {
        bike.setName("Kayak");

        assertEquals("Kayak", bike.getName());
    }

    @Test
    @DisplayName("Equipment: empty name \"\" is rejected")
    void equipmentNameEmptyLiteral() {
        bike.setName("");

        assertEquals("Bike", bike.getName());
    }

    @Test
    @DisplayName("Equipment: empty name from user input is rejected")
    void equipmentNameEmptyFromInput() {

        bike.setName(new String(""));

        assertEquals("Bike", bike.getName());
    }

    @Test
    @DisplayName("Equipment: null name is rejected")
    void equipmentNameNull() {
        bike.setName(null);

        assertEquals("Bike", bike.getName());
    }

    @Test
    @DisplayName("Equipment: all-spaces name is rejected")
    void equipmentNameBlank() {
        bike.setName("   ");

        assertEquals("Bike", bike.getName());
    }

    @Test
    @DisplayName("Equipment: constructor with empty name doesn't store it")
    void equipmentConstructorEmptyName() {
        Equipment e = new Equipment("", true);

        assertNotEquals("", e.getName());
    }


    @Test
    @DisplayName("User: a normal name is accepted")
    void userNameValid() {
        customer.setName("Jordan");

        assertEquals("Jordan", customer.getName());
    }

    @Test
    @DisplayName("User: empty name \"\" is rejected")
    void userNameEmptyLiteral() {
        customer.setName("");

        assertEquals("Alex", customer.getName());
    }

    @Test
    @DisplayName("User: empty name from user input is rejected")
    void userNameEmptyFromInput() {
        customer.setName(new String(""));

        assertEquals("Alex", customer.getName());
    }

    @Test
    @DisplayName("User: null name is rejected")
    void userNameNull() {
        customer.setName(null);

        assertEquals("Alex", customer.getName());
    }

    @Test
    @DisplayName("User: all-spaces name is rejected")
    void userNameBlank() {
        customer.setName("   ");

        assertEquals("Alex", customer.getName());
    }


    @Test
    @DisplayName("Checkout: a named customer is accepted")
    void checkoutCustomerValid() {
        Checkout c = new Checkout();
        c.setCustomer(customer);

        assertSame(customer, c.getCustomer());
    }

    @Test
    @DisplayName("Checkout: a customer with no name is rejected")
    void checkoutCustomerNoName() {
        Checkout c = new Checkout();
        c.setCustomer(customer);

        c.setCustomer(new Customer());   // never given a name

        assertSame(customer, c.getCustomer());
    }

    @Test
    @DisplayName("Checkout: setCustomer(null) is rejected without crashing")
    void checkoutCustomerNull() {
        Checkout c = new Checkout();
        c.setCustomer(customer);

        assertDoesNotThrow(() -> c.setCustomer(null));
        assertSame(customer, c.getCustomer());
    }


    @Test
    @DisplayName("Checkout: named equipment is accepted")
    void checkoutEquipmentValid() {
        Checkout c = new Checkout();
        c.setEquipment(bike);

        assertSame(bike, c.getEquipment());
    }

    @Test
    @DisplayName("Checkout: equipment with no name is rejected")
    void checkoutEquipmentNoName() {
        Checkout c = new Checkout();
        c.setEquipment(bike);

        c.setEquipment(new Equipment());

        assertSame(bike, c.getEquipment());
    }

    @Test
    @DisplayName("Checkout: setEquipment(null) is rejected without crashing")
    void checkoutEquipmentNull() {
        Checkout c = new Checkout();
        c.setEquipment(bike);

        assertDoesNotThrow(() -> c.setEquipment(null));
        assertSame(bike, c.getEquipment());
    }



    @Test
    @DisplayName("Checkout: a valid checkout still works after validation was added")
    void checkoutConstructorValid() {
        Checkout c = new Checkout(customer, bike, new Date());

        assertSame(customer, c.getCustomer());
        assertSame(bike, c.getEquipment());
        assertFalse(bike.isAvailable());
    }
}