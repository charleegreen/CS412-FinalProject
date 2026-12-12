import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class EquipmentTest {

    // allEquipment is static, so it's shared by every test.
    // Reset it before each one so tests don't leak into each other.
    @BeforeEach
    void resetList() {
        Equipment.setAllEquipment(new ArrayList<>());
    }

    @Test
    @DisplayName("Constructor sets name and availability")
    void constructorSetsFields() {
        Equipment bike = new Equipment("Bike", true);

        assertEquals("Bike", bike.getName());
        assertTrue(bike.isAvailable());
    }

    @Test
    @DisplayName("Setters update name and availability")
    void settersWork() {
        Equipment e = new Equipment("Kayak", true);
        e.setName("Canoe");
        e.setAvailable(false);

        assertEquals("Canoe", e.getName());
        assertFalse(e.isAvailable());
    }

    @Test
    @DisplayName("getAllEquipment is the same list no matter which object you ask")
    void allEquipmentIsShared() {
        Equipment a = new Equipment("A", true);
        Equipment b = new Equipment("B", true);

        assertSame(a.getAllEquipment(), b.getAllEquipment());
    }

    @Test
    @DisplayName("RemoveEquipment removes the item from the master list")
    void removeEquipment() {
        Equipment bike = new Equipment("Bike", true);
        bike.getAllEquipment().add(bike);

        bike.RemoveEquipment(bike);

        assertFalse(bike.getAllEquipment().contains(bike));
        assertEquals(0, bike.getAllEquipment().size());
    }

    @Test
    @DisplayName("Removing something that isn't in the list does nothing")
    void removeMissingEquipment() {
        Equipment bike = new Equipment("Bike", true);
        Equipment ghost = new Equipment("Ghost", true);
        bike.getAllEquipment().add(bike);

        bike.RemoveEquipment(ghost);

        assertEquals(1, bike.getAllEquipment().size());
    }

    @Test
    @DisplayName("changeAvailability flips available -> unavailable")
    void changeAvailabilityToFalse() {
        Equipment bike = new Equipment("Bike", true);
        bike.getAllEquipment().add(bike);

        bike.changeAvailability(bike);

        assertFalse(bike.isAvailable());
    }

    @Test
    @DisplayName("changeAvailability flips unavailable -> available")
    void changeAvailabilityToTrue() {
        Equipment bike = new Equipment("Bike", false);
        bike.getAllEquipment().add(bike);

        bike.changeAvailability(bike);

        assertTrue(bike.isAvailable());
    }

    @Test
    @DisplayName("changeAvailability only changes the item you passed in")
    void changeAvailabilityLeavesOthersAlone() {
        Equipment bike = new Equipment("Bike", true);
        Equipment kayak = new Equipment("Kayak", true);
        bike.getAllEquipment().add(bike);
        bike.getAllEquipment().add(kayak);

        bike.changeAvailability(bike);

        assertFalse(bike.isAvailable());
        assertTrue(kayak.isAvailable());
    }

    @Test
    @DisplayName("changeAvailability does nothing for equipment not in the list")
    void changeAvailabilityNotInList() {
        Equipment bike = new Equipment("Bike", true);

        bike.changeAvailability(bike);

        assertTrue(bike.isAvailable());
    }
}