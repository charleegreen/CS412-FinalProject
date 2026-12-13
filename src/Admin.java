import java.util.ArrayList;

public class Admin extends User {

    public Admin(){
        System.out.println("basic admin");
    }

    public Admin(String name, String username, String password){
        super(name, username, password);
    }


    public void AddEquipment(Equipment equipment){
        Equipment e = new Equipment();
        e.getAllEquipment().add(equipment);
    }

    public void EditEquipment(String equipmentName, String newName, boolean newAvailability){
        Equipment eq = new Equipment();
        ArrayList<Equipment> list= eq.getAllEquipment();
        for (Equipment equip : list) {
            if (equipmentName.equalsIgnoreCase(equip.getName())) {
                equip.setName(newName);
                equip.setAvailable(newAvailability);
            }
        }
    }


    @Override
    ArrayList<Equipment> viewEquipment() {
        Equipment equipment = new Equipment();
        ArrayList<Equipment> all = equipment.getAllEquipment();
        return all;
    }

    public void RemoveEquipment(Equipment equipment) {
        Equipment e = new Equipment();
        e.RemoveEquipment(equipment);
    }

    public Customer viewBorrower(Checkout c) {
        return c.getCustomer();
    }
}
