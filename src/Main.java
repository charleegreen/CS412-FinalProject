import java.util.ArrayList;
import java.util.Date;
import java.time.LocalDate;
import java.time.ZoneId;


public class Main {

    private static int passed = 0;
    private static int failed = 0;

    public static void main(String[] args) {

        new UserModel();
        try {
            UserModel.insertUser(new Admin("Boss", "admin", "admin123"));
            System.out.println("Test admin created");
        } catch (RuntimeException e) {
            System.out.println("Test admin already exists");
        }
        LoginPanel login = new LoginPanel();
        new LoginController(login);


    }

}
