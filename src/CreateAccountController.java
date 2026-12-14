import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CreateAccountController {

    private CreateAccountPanel view;
    private boolean makeAdmin;

    public CreateAccountController(CreateAccountPanel view){
        this(view, false);
    }

    public CreateAccountController(CreateAccountPanel view, boolean makeAdmin) {
        this.view = view;
        this.makeAdmin = makeAdmin;


        view.addActionListenerCreate(new CreateListener());
        view.addActionListenerCancel(new CancelListener());
    }

    private class CreateListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String name = view.getFullName();
            String username = view.getUsername();
            String password = view.getPassword();
            String confirm = view.getConfirmPassword();

            // check the input BEFORE making a Customer
            if (name.isBlank() || username.isBlank() || password.isBlank()) {
                view.showMessage("Please fill in every field.");
                return;
            }
            if (!password.equals(confirm)) {
                view.showMessage("Passwords don't match.");
                return;
            }

            User newUser;
            if (makeAdmin) {
                newUser = new Admin(name, username, password);
            } else {
                newUser = new Customer(name, username, password);
            }

            try {
                UserModel.insertUser(newUser);

            } catch (RuntimeException ex) {
                // username is UNIQUE in the database
                view.showMessage("That username is already taken.");
                return;
            }

            if (makeAdmin) {
                view.showMessage("Admin added.");
            } else {
                view.showMessage("Account created! You can log in now.");
            }
            view.dispose();
        }
    }

    private class CancelListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            view.dispose();
        }
    }
}
