import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.*;

public class SmartExpenseManager {

    static final String FILE_NAME = "users.txt";

    public static void main(String[] args) {
        loginScreen();
    }

    static void loginScreen() {

        JFrame frame = new JFrame("Login / Register");
        frame.setSize(350,250);
        frame.setLayout(new GridLayout(4,2,5,5));
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JTextField userField = new JTextField();
        JPasswordField passField = new JPasswordField();

        JButton loginBtn = new JButton("Login");
        JButton registerBtn = new JButton("Register");

        frame.add(new JLabel("Username:"));
        frame.add(userField);
        frame.add(new JLabel("Password:"));
        frame.add(passField);
        frame.add(loginBtn);
        frame.add(registerBtn);

        // REGISTER
        registerBtn.addActionListener(e -> {
            String username = userField.getText().trim();
            String password = new String(passField.getPassword()).trim();

            if(username.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(frame,"Enter Username & Password!");
                return;
            }

            try {
                FileWriter fw = new FileWriter(FILE_NAME, true);
                fw.write(username + "," + password + "\n");
                fw.close();
                JOptionPane.showMessageDialog(frame,"Registered Successfully!");
                userField.setText("");
                passField.setText("");
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(frame,"Error Saving User!");
            }
        });

        // LOGIN
        loginBtn.addActionListener(e -> {
            String username = userField.getText().trim();
            String password = new String(passField.getPassword()).trim();

            boolean found = false;

            try {
                File file = new File(FILE_NAME);
                if(!file.exists()) {
                    JOptionPane.showMessageDialog(frame,"No Users Registered Yet!");
                    return;
                }

                BufferedReader br = new BufferedReader(new FileReader(FILE_NAME));
                String line;

                while((line = br.readLine()) != null) {
                    String[] data = line.split(",");
                    if(data[0].equals(username) && data[1].equals(password)) {
                        found = true;
                        break;
                    }
                }

                br.close();

            } catch (IOException ex) {
                JOptionPane.showMessageDialog(frame,"Error Reading File!");
            }

            if(found) {
                frame.dispose();
                expenseTracker();
            } else {
                JOptionPane.showMessageDialog(frame,"Invalid Login!");
            }
        });

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    static void expenseTracker() {

        JFrame frame = new JFrame("Smart Expense Management System");
        frame.setSize(900,600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        JPanel topPanel = new JPanel(new GridLayout(6,2,5,5));

        JTextField amountField = new JTextField();
        JTextField categoryField = new JTextField();
        JTextField descField = new JTextField();
        JTextField budgetField = new JTextField();
        JTextField incomeField = new JTextField();

        JButton addBtn = new JButton("Add Expense");
        JButton setBudgetBtn = new JButton("Set Budget");

        topPanel.add(new JLabel("Amount:"));
        topPanel.add(amountField);
        topPanel.add(new JLabel("Category:"));
        topPanel.add(categoryField);
        topPanel.add(new JLabel("Description:"));
        topPanel.add(descField);
        topPanel.add(new JLabel("Monthly Budget:"));
        topPanel.add(budgetField);
        topPanel.add(new JLabel("Monthly Income:"));
        topPanel.add(incomeField);
        topPanel.add(setBudgetBtn);
        topPanel.add(addBtn);

        frame.add(topPanel, BorderLayout.NORTH);

        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("Amount");
        model.addColumn("Category");
        model.addColumn("Description");

        JTable table = new JTable(model);
        frame.add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel();

        JLabel totalLabel = new JLabel("Total: ₹0");
        JLabel savingsLabel = new JLabel("Savings: ₹0");

        JButton deleteBtn = new JButton("Delete");
        JButton predictBtn = new JButton("Predict");
        JButton reportBtn = new JButton("Weekly Report");
        JButton exportBtn = new JButton("Export CSV");

        bottomPanel.add(deleteBtn);
        bottomPanel.add(predictBtn);
        bottomPanel.add(reportBtn);
        bottomPanel.add(exportBtn);
        bottomPanel.add(totalLabel);
        bottomPanel.add(savingsLabel);

        frame.add(bottomPanel, BorderLayout.SOUTH);

        final double[] total = {0};
        final double[] budget = {0};
        final double[] income = {0};

        setBudgetBtn.addActionListener(e -> {
            try {
                budget[0] = Double.parseDouble(budgetField.getText());
                income[0] = Double.parseDouble(incomeField.getText());
                JOptionPane.showMessageDialog(frame,"Budget & Income Set!");
            } catch(Exception ex) {
                JOptionPane.showMessageDialog(frame,"Enter valid numbers!");
            }
        });

        addBtn.addActionListener(e -> {
            try {
                double amount = Double.parseDouble(amountField.getText());
                String cat = categoryField.getText();
                String desc = descField.getText();

                model.addRow(new Object[]{amount,cat,desc});
                total[0] += amount;

                totalLabel.setText("Total: ₹"+total[0]);
                savingsLabel.setText("Savings: ₹"+(income[0]-total[0]));

                if(budget[0] > 0 && total[0] > budget[0]) {
                    JOptionPane.showMessageDialog(frame,"⚠ Budget Exceeded!");
                }

                amountField.setText("");
                categoryField.setText("");
                descField.setText("");

            } catch(Exception ex) {
                JOptionPane.showMessageDialog(frame,"Enter valid amount!");
            }
        });

        deleteBtn.addActionListener(e -> {
            int row = table.getSelectedRow();
            if(row != -1) {
                double val = Double.parseDouble(model.getValueAt(row,0).toString());
                total[0] -= val;
                model.removeRow(row);
                totalLabel.setText("Total: ₹"+total[0]);
                savingsLabel.setText("Savings: ₹"+(income[0]-total[0]));
            }
        });

        predictBtn.addActionListener(e -> {
            if(model.getRowCount()>0) {
                double avg = total[0] / model.getRowCount();
                double predicted = avg * 30;
                JOptionPane.showMessageDialog(frame,"Predicted Monthly Expense: ₹"+predicted);
            }
        });

        reportBtn.addActionListener(e -> {
            String mood = (budget[0] > 0 && total[0] > budget[0]) ?
                    "Overspending 😬" : "Smart Saver 😇";

            JOptionPane.showMessageDialog(frame,
                    "------ Weekly Report ------\n" +
                    "Total Expense: ₹"+total[0]+"\n" +
                    "Budget: ₹"+budget[0]+"\n" +
                    "Savings: ₹"+(income[0]-total[0])+"\n" +
                    "Status: "+mood);
        });

        exportBtn.addActionListener(e -> {
            try {
                FileWriter writer = new FileWriter("ExpenseReport.csv");
                writer.write("Amount,Category,Description\n");
                for(int i=0;i<model.getRowCount();i++) {
                    writer.write(
                            model.getValueAt(i,0)+","+
                            model.getValueAt(i,1)+","+
                            model.getValueAt(i,2)+"\n");
                }
                writer.close();
                JOptionPane.showMessageDialog(frame,"Exported Successfully!");
            } catch(IOException ex) {
                JOptionPane.showMessageDialog(frame,"Error exporting file!");
            }
        });

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}