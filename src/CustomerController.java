import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;

public class CustomerController {

    private CustomerPanel view;
    private Customer customer;

    private static final String[] EQUIPMENT_COLUMNS = {"ID", "Name"};
    private static final String[] HISTORY_COLUMNS =
            {"Checkout ID", "Equipment", "Checked Out", "Return Date", "Returned"};
    private static final SimpleDateFormat DATE_FORMAT = new SimpleDateFormat("yyyy-MM-dd");

    public CustomerController(CustomerPanel view, Customer customer) {
        this.view = view;
        this.customer = customer;

        view.addActionListenerAvailable(new AvailableListener());
        view.addActionListenerHistory(new HistoryListener());
        view.addActionListenerReturn(new ReturnListener());
        view.addActionListenerLogout(new LogoutListener());
        view.addActionListenerCheckout(new CheckoutListener());

        reloadData();
        showAvailable();
    }

    private void reloadData() {
        ArrayList<User> users = UserModel.getAllUsers();
        ArrayList<Equipment> equipment = UserModel.getAllEquipment();
        Equipment.setAllEquipment(equipment);

        ArrayList<Checkout> shared = new Checkout().getAllcheckouts();
        shared.clear();
        shared.addAll(UserModel.getAllCheckouts(users, equipment));

        for (User u : users) {
            if (u instanceof Customer && u.getId() == customer.getId()) {
                customer = (Customer) u;
            }
        }
    }

    private String formatDate(Date d) {
        return d == null ? "" : DATE_FORMAT.format(d);
    }

    private ArrayList<Checkout> currentRentals() {
        ArrayList<Checkout> current = new ArrayList<>();
        for (Checkout c : customer.viewCheckoutHistory()) {
            if (!c.isReturned()) {
                current.add(c);
            }
        }
        return current;
    }


    private void showAvailable() {
        ArrayList<Equipment> available = customer.viewEquipment();
        Object[][] rows = new Object[available.size()][];
        for (int i = 0; i < available.size(); i++) {
            Equipment e = available.get(i);
            rows[i] = new Object[]{e.getId(), e.getName()};
        }
        view.setInfo("Hi " + customer.getName() + "! Here's everything available right now.");
        view.showTable(EQUIPMENT_COLUMNS, rows);
        view.showCheckoutRow(true);
    }

    private void showHistory() {
        ArrayList<Checkout> history = customer.viewCheckoutHistory();
        Object[][] rows = new Object[history.size()][];
        for (int i = 0; i < history.size(); i++) {
            Checkout c = history.get(i);
            rows[i] = new Object[]{
                    c.getId(),
                    c.getEquipment() == null ? "?" : c.getEquipment().getName(),
                    formatDate(c.getCheckoutDate()),
                    formatDate(c.getReturnDate()),
                    c.isReturned() ? "Yes" : "No"
            };
        }
        view.setInfo("Your checkout history");
        view.showTable(HISTORY_COLUMNS, rows);
        view.showCheckoutRow(false);
    }


    private class AvailableListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            reloadData();
            showAvailable();
        }
    }

    private class HistoryListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            reloadData();
            showHistory();
        }
    }

    private class CheckoutListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            int id = view.getSelectedId();
            Equipment picked = null;
            for (Equipment eq : customer.viewEquipment()) {
                if (eq.getId() == id) {
                    picked = eq;
                }
            }
            if (picked == null) {
                view.showMessage("Click an item in the table first.");
                return;
            }

            Date returnBy = Date.from(LocalDate.now().plusDays(view.getDays())
                    .atStartOfDay(ZoneId.systemDefault()).toInstant());
            customer.checkOutEquipment(picked, returnBy);

            if (picked.isAvailable()) {
                // checkOutEquipment refused it
                view.showMessage("Sorry, that item couldn't be checked out.");
                return;
            }

            // find the checkout that was just made and save it
            for (Checkout c : currentRentals()) {
                if (c.getEquipment() == picked && c.getId() == 0) {
                    UserModel.insertCheckout(c);
                }
            }
            UserModel.updateEquipment(picked);

            view.showMessage("You checked out " + picked.getName()
                    + ". Please return it by " + formatDate(returnBy) + ".");
            reloadData();
            showAvailable();
        }
    }

    private class ReturnListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            reloadData();
            ArrayList<Checkout> current = currentRentals();

            if (current.isEmpty()) {
                view.showMessage("You don't have any current rentals.");
                return;
            }

            String[] options = new String[current.size()];
            for (int i = 0; i < current.size(); i++) {
                Checkout c = current.get(i);
                options[i] = c.getEquipment().getName() + "  (due " + formatDate(c.getReturnDate()) + ")";
            }

            int choice = view.chooseFromList("Which item are you returning?", options);
            if (choice == -1) {
                return;   // cancelled
            }

            Checkout returning = current.get(choice);
            Equipment eq = returning.getEquipment();
            customer.returnEquipment(eq);
            UserModel.updateCheckout(returning);
            UserModel.updateEquipment(eq);

            view.showMessage("Thanks! " + eq.getName() + " has been returned.");
            reloadData();
            showAvailable();
        }
    }

    private class LogoutListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            view.dispose();
            LoginPanel login = new LoginPanel();
            new LoginController(login);
        }
    }
}