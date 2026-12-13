import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.Date;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class AdminTest {

    private Admin admin;

    @BeforeEach
    void setUp() {
        Equipment.setAllEquipment(new ArrayList<>());
        new Checkout().getAllcheckouts().clear();
        admin = new Admin();
    }

    @Test
    @DisplayName("AddEquipment puts the item in the master list")
    void addEquipment() {
        Equipment bike = new Equipment("Bike", true);

        admin.AddEquipment(bike);

        assertTrue(admin.viewEquipment().contains(bike));
        assertEquals(1, admin.viewEquipment().size());
    }

    @Test
    @DisplayName("Admin sees ALL equipment, including checked-out items")
    void viewEquipmentShowsEverything() {
        admin.AddEquipment(new Equipment("Bike", true));
        admin.AddEquipment(new Equipment("Kayak", false));

        assertEquals(2, admin.viewEquipment().size());
    }

    @Test
    @DisplayName("RemoveEquipment takes the item out of the list")
    void removeEquipment() {
        Equipment bike = new Equipment("Bike", true);
        Equipment kayak = new Equipment("Kayak", true);
        admin.AddEquipment(bike);
        admin.AddEquipment(kayak);

        admin.RemoveEquipment(bike);

        assertFalse(admin.viewEquipment().contains(bike));
        assertTrue(admin.viewEquipment().contains(kayak));
    }

    @Test
    @DisplayName("EditEquipment renames and updates availability (string literal)")
    void editEquipmentWithLiteral() {
        Equipment bike = new Equipment("Bike", true);
        admin.AddEquipment(bike);

        admin.EditEquipment("Bike", "Mountain Bike", false);

        assertEquals("Mountain Bike", bike.getName());
        assertFalse(bike.isAvailable());
    }

    @Test
    @DisplayName("EditEquipment works when the name comes from user input")
    void editEquipmentWithTypedName() {
        Equipment bike = new Equipment("Bike", true);
        admin.AddEquipment(bike);

        String typedName = new String("Bike");
        admin.EditEquipment(typedName, "Mountain Bike", false);

        assertEquals("Mountain Bike", bike.getName());
        assertFalse(bike.isAvailable());
    }

    @Test
    @DisplayName("EditEquipment leaves non-matching equipment alone")
    void editEquipmentOnlyMatches() {
        Equipment bike = new Equipment("Bike", true);
        Equipment kayak = new Equipment("Kayak", true);
        admin.AddEquipment(bike);
        admin.AddEquipment(kayak);

        admin.EditEquipment("Bike", "Mountain Bike", false);

        assertEquals("Kayak", kayak.getName());
        assertTrue(kayak.isAvailable());
    }
    @Test
    @DisplayName("viewBorrower returns the customer who checked the item out")
    void viewBorrowerReturnsCustomer() {
        Customer alex = new Customer("Alex", "username", "password");
        Equipment bike = new Equipment("Bike", true);
        admin.AddEquipment(bike);

        Checkout c = new Checkout(alex, bike, new Date());

        assertSame(alex, admin.viewBorrower(c));
    }

    @Test
    @DisplayName("viewBorrower picks the right person when two customers share a name")
    void viewBorrowerSameName() {
        Customer alex1 = new Customer("Alex", "Alex1", "password");
        Customer alex2 = new Customer("Alex", "alex2", "password");
        Equipment bike = new Equipment("Bike", true);
        admin.AddEquipment(bike);

        Checkout c = new Checkout(alex2, bike, new Date());

        assertSame(alex2, admin.viewBorrower(c));
    }

    @Test
    @DisplayName("viewAllCheckouts is empty when nothing has been checked out")
    void viewAllCheckoutsEmpty() {
        assertNotNull(admin.viewAllCheckouts());
        assertTrue(admin.viewAllCheckouts().isEmpty());
    }

    @Test
    @DisplayName("viewAllCheckouts returns every checkout")
    void viewAllCheckoutsReturnsAll() {
        Customer alex = new Customer("Alex", "alex1", "pw");
        Equipment bike = new Equipment("Bike", true);
        Equipment kayak = new Equipment("Kayak", true);
        admin.AddEquipment(bike);
        admin.AddEquipment(kayak);

        Checkout c1 = new Checkout(alex, bike, new Date());
        Checkout c2 = new Checkout(alex, kayak, new Date());

        ArrayList<Checkout> result = admin.viewAllCheckouts();
        assertEquals(2, result.size());
        assertTrue(result.contains(c1));
        assertTrue(result.contains(c2));
    }

    @Test
    @DisplayName("Changing the list from viewAllCheckouts doesn't change the real list")
    void viewAllCheckoutsIsCopy() {
        Customer alex = new Customer("Alex", "alex1", "pw");
        Equipment bike = new Equipment("Bike", true);
        admin.AddEquipment(bike);
        new Checkout(alex, bike, new Date());

        admin.viewAllCheckouts().clear();

        assertEquals(1, admin.viewAllCheckouts().size());
    }


    @Test
    @DisplayName("viewCheckoutsForOneEquipment only returns that item's checkouts")
    void checkoutsForOneOnlyThatItem() {
        Customer alex = new Customer("Alex", "alex1", "pw");
        Equipment bike = new Equipment("Bike", true);
        Equipment kayak = new Equipment("Kayak", true);
        admin.AddEquipment(bike);
        admin.AddEquipment(kayak);

        Checkout bikeCheckout = new Checkout(alex, bike, new Date());
        new Checkout(alex, kayak, new Date());

        ArrayList<Checkout> result = admin.viewCheckoutsForOneEquipment(bike);
        assertEquals(1, result.size());
        assertSame(bikeCheckout, result.get(0));
    }

    @Test
    @DisplayName("viewCheckoutsForOneEquipment includes past (returned) checkouts")
    void checkoutsForOneIncludesHistory() {
        Customer alex = new Customer("Alex", "alex1", "pw");
        Equipment bike = new Equipment("Bike", true);
        admin.AddEquipment(bike);

        alex.checkOutEquipment(bike, new Date());
        alex.returnEquipment(bike);
        alex.checkOutEquipment(bike, new Date());

        assertEquals(2, admin.viewCheckoutsForOneEquipment(bike).size());
    }

    @Test
    @DisplayName("viewCheckoutsForOneEquipment gives an empty list, not null, when there are none")
    void checkoutsForOneEmpty() {
        Equipment bike = new Equipment("Bike", true);
        admin.AddEquipment(bike);

        ArrayList<Checkout> result = admin.viewCheckoutsForOneEquipment(bike);

        assertNotNull(result);
        assertTrue(result.isEmpty());
    }

    @Test
    @DisplayName("Changing the list from viewCheckoutsForOneEquipment doesn't change the real list")
    void checkoutsForOneIsCopy() {
        Customer alex = new Customer("Alex", "alex1", "pw");
        Equipment bike = new Equipment("Bike", true);
        admin.AddEquipment(bike);
        new Checkout(alex, bike, new Date());

        admin.viewCheckoutsForOneEquipment(bike).clear();

        assertEquals(1, admin.viewAllCheckouts().size());
    }
}