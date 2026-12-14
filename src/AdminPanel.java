import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionListener;

public class AdminPanel extends JFrame {

    // top menu
    private JButton recordsButton, adjustButton;

    // the two screens, swapped with a CardLayout
    private JPanel cards;
    private CardLayout cardLayout;

    // ---- View Records screen ----
    private JTextField recordsSearchField;
    private JButton allCheckoutsButton, customerButton, equipHistoryButton, logoutButton;
    private JLabel recordsInfoLabel;
    private JTable recordsTable;

    // ---- Adjust Equipment screen ----
    private JTextField equipSearchField;
    private JButton equipSearchButton, showAllEquipButton;
    private JCheckBox addBox, editBox, deleteBox;
    private JTextField equipNameField;
    private JCheckBox availableBox;
    private JButton applyButton;
    private JTable equipTable;

    public AdminPanel() {
        recordsButton = new JButton("View Records");
        adjustButton = new JButton("Adjust Equipment");
        logoutButton = new JButton("Log Out");

        recordsSearchField = new JTextField(12);
        allCheckoutsButton = new JButton("All Checkouts");
        customerButton = new JButton("View Customer");
        equipHistoryButton = new JButton("Equipment History");
        recordsInfoLabel = new JLabel(" ");
        recordsTable = new JTable();

        equipSearchField = new JTextField(12);
        equipSearchButton = new JButton("Search");
        showAllEquipButton = new JButton("Show All");
        addBox = new JCheckBox("Add");
        editBox = new JCheckBox("Edit");
        deleteBox = new JCheckBox("Delete");
        equipNameField = new JTextField(12);
        availableBox = new JCheckBox("Available", true);
        applyButton = new JButton("Apply");
        equipTable = new JTable();

        initializeAdmin();
    }

    public void initializeAdmin() {
        // top menu
        JPanel menu = new JPanel();
        menu.add(recordsButton);
        menu.add(adjustButton);
        menu.add(logoutButton);

        // ---- View Records screen ----
        JPanel recordsOptions = new JPanel();
        recordsOptions.add(allCheckoutsButton);
        recordsOptions.add(new JLabel("Search:"));
        recordsOptions.add(recordsSearchField);
        recordsOptions.add(customerButton);
        recordsOptions.add(equipHistoryButton);

        JPanel recordsTop = new JPanel(new GridLayout(0, 1));
        recordsTop.add(recordsOptions);
        recordsTop.add(recordsInfoLabel);

        JPanel recordsScreen = new JPanel(new BorderLayout());
        recordsScreen.add(recordsTop, BorderLayout.NORTH);
        recordsScreen.add(new JScrollPane(recordsTable), BorderLayout.CENTER);

        // ---- Adjust Equipment screen ----
        JPanel searchRow = new JPanel();
        searchRow.add(new JLabel("Search:"));
        searchRow.add(equipSearchField);
        searchRow.add(equipSearchButton);
        searchRow.add(showAllEquipButton);

        // a ButtonGroup makes the check boxes "pick only one"
        ButtonGroup modeGroup = new ButtonGroup();
        modeGroup.add(addBox);
        modeGroup.add(editBox);
        modeGroup.add(deleteBox);

        JPanel modeRow = new JPanel();
        modeRow.add(addBox);
        modeRow.add(editBox);
        modeRow.add(deleteBox);

        JPanel fieldsRow = new JPanel();
        fieldsRow.add(new JLabel("Name:"));
        fieldsRow.add(equipNameField);
        fieldsRow.add(availableBox);
        fieldsRow.add(applyButton);

        JPanel adjustTop = new JPanel(new GridLayout(0, 1));
        adjustTop.add(searchRow);
        adjustTop.add(modeRow);
        adjustTop.add(fieldsRow);
        adjustTop.add(new JLabel("  Edit / Delete: click a row in the table first."));

        JPanel adjustScreen = new JPanel(new BorderLayout());
        adjustScreen.add(adjustTop, BorderLayout.NORTH);
        adjustScreen.add(new JScrollPane(equipTable), BorderLayout.CENTER);

        // stack the two screens
        cardLayout = new CardLayout();
        cards = new JPanel(cardLayout);
        cards.add(recordsScreen, "records");
        cards.add(adjustScreen, "adjust");

        setLayout(new BorderLayout());
        add(menu, BorderLayout.NORTH);
        add(cards, BorderLayout.CENTER);

        setTitle("Admin");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(750, 450);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    // ---------- switching screens ----------

    public void showRecordsScreen() {
        cardLayout.show(cards, "records");
    }

    public void showAdjustScreen() {
        cardLayout.show(cards, "adjust");
    }

    // ---------- tables ----------

    public void showRecordsTable(String[] columns, Object[][] rows) {
        recordsTable.setModel(new DefaultTableModel(rows, columns));
    }

    public void showEquipmentTable(String[] columns, Object[][] rows) {
        equipTable.setModel(new DefaultTableModel(rows, columns));
    }

    public void setRecordsInfo(String text) {
        recordsInfoLabel.setText("  " + text);
    }

    // id from the first column of the clicked equipment row, or -1 if none
    public int getSelectedEquipmentId() {
        int row = equipTable.getSelectedRow();
        if (row == -1) {
            return -1;
        }
        return (int) equipTable.getValueAt(row, 0);
    }

    // ---------- getters ----------

    public String getRecordsSearch() {
        return recordsSearchField.getText();
    }

    public String getEquipmentSearch() {
        return equipSearchField.getText();
    }

    public String getEquipmentName() {
        return equipNameField.getText();
    }

    public boolean isAvailableChecked() {
        return availableBox.isSelected();
    }

    public boolean isAddSelected() {
        return addBox.isSelected();
    }

    public boolean isEditSelected() {
        return editBox.isSelected();
    }

    public boolean isDeleteSelected() {
        return deleteBox.isSelected();
    }

    public void clearEquipmentFields() {
        equipNameField.setText("");
        availableBox.setSelected(true);
    }

    public void showMessage(String message) {
        JOptionPane.showMessageDialog(this, message);
    }

    // ---------- listeners ----------

    public void addActionListenerRecords(ActionListener listener) {
        recordsButton.addActionListener(listener);
    }

    public void addActionListenerAdjust(ActionListener listener) {
        adjustButton.addActionListener(listener);
    }

    public void addActionListenerAllCheckouts(ActionListener listener) {
        allCheckoutsButton.addActionListener(listener);
    }

    public void addActionListenerCustomer(ActionListener listener) {
        customerButton.addActionListener(listener);
    }

    public void addActionListenerEquipHistory(ActionListener listener) {
        equipHistoryButton.addActionListener(listener);
    }

    public void addActionListenerEquipSearch(ActionListener listener) {
        equipSearchButton.addActionListener(listener);
    }

    public void addActionListenerShowAllEquip(ActionListener listener) {
        showAllEquipButton.addActionListener(listener);
    }

    public void addActionListenerApply(ActionListener listener) {
        applyButton.addActionListener(listener);
    }

    public void addActionListenerLogout(ActionListener listener){
        logoutButton.addActionListener(listener);
    }
}