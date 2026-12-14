import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionListener;

public class CustomerPanel extends JFrame {

    private JButton availableButton, historyButton, returnButton, logoutButton;
    private JLabel infoLabel;
    private JTable table;

    // bottom row, only shown on the "available" screen
    private JPanel checkoutRow;
    private JSpinner daysSpinner;
    private JButton checkoutButton;

    public CustomerPanel() {
        availableButton = new JButton("Available Equipment");
        historyButton = new JButton("My History");
        returnButton = new JButton("Return");
        logoutButton = new JButton("Log Out");
        infoLabel = new JLabel(" ");
        table = new JTable();
        daysSpinner = new JSpinner(new SpinnerNumberModel(7, 1, 30, 1));
        checkoutButton = new JButton("Check Out");

        initializeCustomer();
    }

    public void initializeCustomer() {
        JPanel menu = new JPanel();
        menu.add(availableButton);
        menu.add(historyButton);
        menu.add(returnButton);
        menu.add(logoutButton);

        JPanel top = new JPanel(new GridLayout(0, 1));
        top.add(menu);
        top.add(infoLabel);

        checkoutRow = new JPanel();
        checkoutRow.add(new JLabel("Click an item, then borrow it for"));
        checkoutRow.add(daysSpinner);
        checkoutRow.add(new JLabel("days"));
        checkoutRow.add(checkoutButton);

        setLayout(new BorderLayout());
        add(top, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);
        add(checkoutRow, BorderLayout.SOUTH);

        setTitle("Customer");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(650, 400);
        setLocationRelativeTo(null);
        setVisible(true);
    }


    public void showTable(String[] columns, Object[][] rows) {
        table.setModel(new DefaultTableModel(rows, columns));
    }

    public void setInfo(String text) {
        infoLabel.setText("  " + text);
    }

    public void showCheckoutRow(boolean show) {
        checkoutRow.setVisible(show);
    }

    public void showMessage(String message) {
        JOptionPane.showMessageDialog(this, message);
    }

    // pop-up with a drop-down list; returns the index picked, or -1 if cancelled
    public int chooseFromList(String message, String[] options) {
        Object picked = JOptionPane.showInputDialog(this, message, "Return",
                JOptionPane.PLAIN_MESSAGE, null, options, options[0]);
        if (picked == null) {
            return -1;
        }
        for (int i = 0; i < options.length; i++) {
            if (options[i].equals(picked)) {
                return i;
            }
        }
        return -1;
    }


    // id from the first column of the clicked row, or -1 if none
    public int getSelectedId() {
        int row = table.getSelectedRow();
        if (row == -1) {
            return -1;
        }
        return (int) table.getValueAt(row, 0);
    }

    public int getDays() {
        return (int) daysSpinner.getValue();
    }


    public void addActionListenerAvailable(ActionListener listener) {
        availableButton.addActionListener(listener);
    }

    public void addActionListenerHistory(ActionListener listener) {
        historyButton.addActionListener(listener);
    }

    public void addActionListenerReturn(ActionListener listener) {
        returnButton.addActionListener(listener);
    }

    public void addActionListenerLogout(ActionListener listener) {
        logoutButton.addActionListener(listener);
    }

    public void addActionListenerCheckout(ActionListener listener) {
        checkoutButton.addActionListener(listener);
    }
}