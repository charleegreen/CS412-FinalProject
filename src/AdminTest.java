import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class AdminTest {

    private Admin admin;

    @BeforeEach
    void setUp() {
        Equipment.setAllEquipment(new ArrayList<>());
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

        // new String(...) simulates a name typed into a text field or read
        // from the database: same text, but a different String object.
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
}