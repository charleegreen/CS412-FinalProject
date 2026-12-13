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
        return new ArrayList<>(all);
    }

    public void RemoveEquipment(Equipment equipment) {
        Equipment e = new Equipment();
        e.RemoveEquipment(equipment);
    }

    public Customer viewBorrower(Checkout c) {
        return c.getCustomer();
    }

    public ArrayList<Checkout> viewAllCheckouts(){
        Checkout c = new Checkout();
        return  new ArrayList<>(c.getAllcheckouts());
    }

    @Override
    String getRole() {
        return "ADMIN";
    }

    public ArrayList<Checkout> viewCheckoutsForOneEquipment(Equipment e) {
        Checkout c = new Checkout();
        ArrayList<Checkout> all = c.getAllcheckouts();
        ArrayList<Checkout> checkouts = new ArrayList<Checkout>();
        for (Checkout check : all) {
            if (check.getEquipment() == e) {
                checkouts.add(check);
            }
        }
        return checkouts;
    }
}
