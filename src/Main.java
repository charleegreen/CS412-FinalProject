import java.util.ArrayList;
import java.util.Date;
import java.time.LocalDate;
import java.time.ZoneId;


public class Main {

    private static int passed = 0;
    private static int failed = 0;

    public static void main(String[] args) {

        new UserModel();

        Customer alex = new Customer("Alex", "alex" , "pass123");
        Admin boss = new Admin("Boss", "boss" , "admin123");
        UserModel.insertUser(alex);
        UserModel.insertUser(boss);

        Equipment bike = new Equipment("Bike " , true);
        boss.AddEquipment(bike);
        UserModel.insertEquipment(bike);


        Date nextWeek = Date.from(LocalDate.now().plusDays(7)
                .atStartOfDay(ZoneId.systemDefault()).toInstant());
        alex.checkOutEquipment(bike, nextWeek);
        ArrayList<Checkout> history = alex.viewCheckoutHistory();




    }

}
