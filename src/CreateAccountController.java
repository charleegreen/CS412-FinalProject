import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CreateAccountController {

    private CreateAccountPanel view;

    public CreateAccountController(CreateAccountPanel view) {
        this.view = view;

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

            Customer customer = new Customer(name, username, password);

            try {
                UserModel.insertUser(customer);
            } catch (RuntimeException ex) {
                // username is UNIQUE in the database
                view.showMessage("That username is already taken.");
                return;
            }

            view.showMessage("Account created! You can log in now.");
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
