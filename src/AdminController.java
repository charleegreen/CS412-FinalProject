import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

public class AdminController {

    private AdminPanel view;
    private Admin admin;

    private ArrayList<User> users;   // everyone loaded from the database

    private static final String[] CHECKOUT_COLUMNS =
            {"Checkout ID", "Customer", "Equipment", "Checked Out", "Return Date", "Returned"};
    private static final String[] EQUIPMENT_COLUMNS =
            {"ID", "Name", "Available"};
    private static final SimpleDateFormat DATE_FORMAT = new SimpleDateFormat("yyyy-MM-dd");

    public AdminController(AdminPanel view, Admin admin) {
        this.view = view;
        this.admin = admin;

        view.addActionListenerRecords(new RecordsListener());
        view.addActionListenerAdjust(new AdjustListener());
        view.addActionListenerAllCheckouts(new AllCheckoutsListener());
        view.addActionListenerCustomer(new CustomerListener());
        view.addActionListenerEquipHistory(new EquipHistoryListener());
        view.addActionListenerEquipSearch(new EquipSearchListener());
        view.addActionListenerShowAllEquip(new ShowAllEquipListener());
        view.addActionListenerApply(new ApplyListener());
        view.addActionListenerLogout(new LogoutListener());

        reloadData();
        showAllCheckouts();
    }

    // ---------- loading ----------

    // reads everything from the database and fills the in-memory lists
    // that the Admin / Customer / Checkout methods use
    private void reloadData() {
        users = UserModel.getAllUsers();
        ArrayList<Equipment> equipment = UserModel.getAllEquipment();
        Equipment.setAllEquipment(equipment);

        ArrayList<Checkout> shared = new Checkout().getAllcheckouts();
        shared.clear();
        shared.addAll(UserModel.getAllCheckouts(users, equipment));
    }

    // ---------- turning model objects into table rows ----------

    private Object[][] checkoutRows(ArrayList<Checkout> checkouts) {
        Object[][] rows = new Object[checkouts.size()][];
        for (int i = 0; i < checkouts.size(); i++) {
            Checkout c = checkouts.get(i);
            rows[i] = new Object[]{
                    c.getId(),
                    c.getCustomer() == null ? "?" : c.getCustomer().getName(),
                    c.getEquipment() == null ? "?" : c.getEquipment().getName(),
                    formatDate(c.getCheckoutDate()),
                    formatDate(c.getReturnDate()),
                    c.isReturned() ? "Yes" : "No"
            };
        }
        return rows;
    }

    private Object[][] equipmentRows(ArrayList<Equipment> equipment) {
        Object[][] rows = new Object[equipment.size()][];
        for (int i = 0; i < equipment.size(); i++) {
            Equipment e = equipment.get(i);
            rows[i] = new Object[]{e.getId(), e.getName(), e.isAvailable() ? "Yes" : "No"};
        }
        return rows;
    }

    private String formatDate(Date d) {
        return d == null ? "" : DATE_FORMAT.format(d);
    }

    // ---------- finding things from the search box ----------

    private Customer findCustomer(String text) {
        for (User u : users) {
            if (u instanceof Customer &&
                    (text.equalsIgnoreCase(u.getUsername()) || text.equalsIgnoreCase(u.getName()))) {
                return (Customer) u;
            }
        }
        return null;
    }

    private Equipment findEquipmentByName(String text) {
        for (Equipment e : admin.viewEquipment()) {
            if (text.equalsIgnoreCase(e.getName())) {
                return e;
            }
        }
        return null;
    }

    private Equipment findEquipmentById(int id) {
        for (Equipment e : admin.viewEquipment()) {
            if (e.getId() == id) {
                return e;
            }
        }
        return null;
    }

    // ---------- screens ----------

    private void showAllCheckouts() {
        view.setRecordsInfo("All checkouts");
        view.showRecordsTable(CHECKOUT_COLUMNS, checkoutRows(admin.viewAllCheckouts()));
    }

    private void showAllEquipment() {
        view.showEquipmentTable(EQUIPMENT_COLUMNS, equipmentRows(admin.viewEquipment()));
    }

    // ---------- listeners: top menu ----------

    private class RecordsListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            reloadData();
            showAllCheckouts();
            view.showRecordsScreen();
        }
    }

    private class AdjustListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            reloadData();
            showAllEquipment();
            view.showAdjustScreen();
        }
    }

    // ---------- listeners: View Records ----------

    private class AllCheckoutsListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            showAllCheckouts();
        }
    }

    private class CustomerListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String text = view.getRecordsSearch().trim();
            Customer c = findCustomer(text);
            if (c == null) {
                view.showMessage("No customer with that name or username.");
                return;
            }
            view.setRecordsInfo("Customer: " + c.getName()
                    + "   |   Username: " + c.getUsername()
                    + "   |   ID: " + c.getId());
            view.showRecordsTable(CHECKOUT_COLUMNS, checkoutRows(c.viewCheckoutHistory()));
        }
    }

    private class EquipHistoryListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String text = view.getRecordsSearch().trim();
            Equipment eq = findEquipmentByName(text);
            if (eq == null) {
                view.showMessage("No equipment rented with that name.");
                return;
            }
            view.setRecordsInfo("History for: " + eq.getName()
                    + "   |   Available now: " + (eq.isAvailable() ? "Yes" : "No"));
            view.showRecordsTable(CHECKOUT_COLUMNS, checkoutRows(admin.viewCheckoutsForOneEquipment(eq)));
        }
    }

    // ---------- listeners: Adjust Equipment ----------

    private class EquipSearchListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String text = view.getEquipmentSearch().trim().toLowerCase();
            ArrayList<Equipment> matches = new ArrayList<>();
            for (Equipment eq : admin.viewEquipment()) {
                if (eq.getName().toLowerCase().contains(text)) {
                    matches.add(eq);
                }
            }
            view.showEquipmentTable(EQUIPMENT_COLUMNS, equipmentRows(matches));
        }
    }

    private class ShowAllEquipListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            showAllEquipment();
        }
    }

    private class ApplyListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String name = view.getEquipmentName().trim();
            boolean available = view.isAvailableChecked();

            if (view.isAddSelected()) {
                if (name.isBlank()) {
                    view.showMessage("Type a name for the new equipment.");
                    return;
                }
                Equipment eq = new Equipment(name, available);
                admin.AddEquipment(eq);
                UserModel.insertEquipment(eq);
                view.showMessage("Added " + name + ".");

            } else if (view.isEditSelected() || view.isDeleteSelected()) {
                Equipment selected = findEquipmentById(view.getSelectedEquipmentId());
                if (selected == null) {
                    view.showMessage("Click a row in the table first.");
                    return;
                }

                if (view.isEditSelected()) {
                    if (name.isBlank()) {
                        view.showMessage("Type the new name (or the same name).");
                        return;
                    }
                    selected.setName(name);
                    selected.setAvailable(available);
                    UserModel.updateEquipment(selected);
                    view.showMessage("Saved changes.");

                } else {
                    if (!selected.isAvailable()) {
                        view.showMessage("That equipment is checked out. It can't be deleted right now.");
                        return;
                    }
                    admin.RemoveEquipment(selected);
                    UserModel.deleteEquipment(selected);
                    view.showMessage("Deleted " + selected.getName() + ".");
                }

            } else {
                view.showMessage("Pick Add, Edit, or Delete first.");
                return;
            }

            view.clearEquipmentFields();
            reloadData();
            showAllEquipment();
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