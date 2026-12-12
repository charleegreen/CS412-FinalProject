import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;

public class Admin extends User {

    public void AddEquipment(Equipment equipment){
        Equipment e = new Equipment();
        e.getAllEquipment().add(equipment);
    }

    public void EditEquipment(String equipmentName){
        Equipment eq = new Equipment();
        ArrayList<Equipment> list= eq.getAllEquipment();
        for (Equipment equip : list) {
            if (equip.getName() == equipmentName) {
                InputStreamReader inputStreamReader = new InputStreamReader(System.in);
                BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
                try {
                    System.out.print("Enter New Equipment Name: ");
                    equip.setName(bufferedReader.readLine());
                    System.out.print("Enter New Availability: ");
                    equip.setAvailable(Boolean.parseBoolean(bufferedReader.readLine()));
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        }
    }


    @Override
    ArrayList<Equipment> viewEquipment() {
        Equipment equipment = new Equipment();
        ArrayList<Equipment> all = equipment.getAllEquipment();
        return all;
    }
}
