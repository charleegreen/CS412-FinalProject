
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LoginController {

    private LoginPanel view;

    public LoginController(LoginPanel view) {
        this.view = view;

        view.addActionListenerLogin(new LoginButtonListener());
        view.addActionListenerCreate(new CreateButtonListener());
    }

    private class LoginButtonListener implements ActionListener {

        @Override
        public void actionPerformed(ActionEvent e) {
            String username = view.getUsername();
            String password = view.getPassword();

            User user = UserModel.authenticate(username, password);

            if (user instanceof Admin) {
                AdminPanel adminView = new AdminPanel();
                new AdminController(adminView, (Admin) user);
                view.dispose();
            } else if (user instanceof Customer) {
                CustomerPanel customerView = new CustomerPanel();
                new CustomerController(customerView, (Customer) user);
                view.dispose();
            } else {
                view.showMessage("Invalid username or password");
            }
        }

    }

    private class CreateButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            CreateAccountPanel createView = new CreateAccountPanel();
            new CreateAccountController(createView);
        }
    }

}