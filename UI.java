import javax.swing.*;
import java.awt.*;

public class UI {
    ExpenseManager manager;

    public UI(String user) {
        manager = new ExpenseManager(user);

        JFrame frame = new JFrame("Expense Tracker 🌙");
        frame.setSize(550, 550);
        frame.setLayout(null);
        frame.getContentPane().setBackground(new Color(18,18,18));

        JLabel title = new JLabel("Expense Tracker");
        title.setBounds(150, 20, 300, 40);
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 24));

        JTextField amount = new JTextField();
        amount.setBounds(60, 100, 180, 40);
        styleField(amount);

        JComboBox<String> cat = new JComboBox<>(new String[]{"Food","Travel","Shopping"});
        cat.setBounds(270, 100, 200, 40);

        JComboBox<String> type = new JComboBox<>(new String[]{"Expense","Income"});
        type.setBounds(60, 160, 180, 40);

        JComboBox<String> month = new JComboBox<>(new String[]{"Jan","Feb","Mar"});
        month.setBounds(270, 160, 200, 40);

        styleCombo(cat);
        styleCombo(type);
        styleCombo(month);

        JButton add = createButton("Add");
        add.setBounds(60, 230, 130, 45);

        JButton pie = createButton("Pie Chart");
        pie.setBounds(210, 230, 130, 45);

        JButton bar = createButton("Bar Chart");
        bar.setBounds(360, 230, 130, 45);

        JButton dash = createButton("Dashboard");
        dash.setBounds(150, 300, 250, 50);

        JLabel result = new JLabel("Ready");
        result.setBounds(200, 380, 300, 30);
        result.setForeground(Color.WHITE);

        add.addActionListener(e -> {
            try {
                double amt = Double.parseDouble(amount.getText());

                manager.addExpense(new Expense(
                        cat.getSelectedItem().toString(),
                        amt,
                        type.getSelectedItem().toString(),
                        month.getSelectedItem().toString()
                ));

                result.setText("Income: ₹" + manager.getTotalIncome()
                        + " | Expense: ₹" + manager.getTotalExpense());

                amount.setText("");

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(frame, "Enter valid amount!");
            }
        });

        pie.addActionListener(e -> ChartGenerator.showPie(manager));
        bar.addActionListener(e -> ChartGenerator.showBar(manager));
        dash.addActionListener(e -> Dashboard.show(manager));

        frame.add(title);
        frame.add(amount);
        frame.add(cat);
        frame.add(type);
        frame.add(month);
        frame.add(add);
        frame.add(pie);
        frame.add(bar);
        frame.add(dash);
        frame.add(result);

        frame.setVisible(true);
    }

    private void styleField(JTextField f) {
        f.setBackground(new Color(40,40,40));
        f.setForeground(Color.WHITE);
        f.setCaretColor(Color.WHITE);
    }

    private void styleCombo(JComboBox<?> c) {
        c.setBackground(Color.WHITE);
        c.setForeground(Color.BLACK);
    }

    private JButton createButton(String text) {
        JButton b = new JButton(text);
        b.setBackground(new Color(0,150,255));
        b.setForeground(Color.WHITE);
        b.setFocusPainted(false);

        b.setOpaque(true);
        b.setBorderPainted(false);
        b.setContentAreaFilled(true);

        return b;
    }
}