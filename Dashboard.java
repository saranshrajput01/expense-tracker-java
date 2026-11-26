import javax.swing.*;
import java.awt.*;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;

import org.jfree.data.general.DefaultPieDataset;
import org.jfree.data.category.DefaultCategoryDataset;

public class Dashboard {

    public static void show(ExpenseManager m) {

        JFrame f = new JFrame("Dashboard 📊");
        f.setSize(800, 500);
        f.setLayout(new BorderLayout());
        f.getContentPane().setBackground(Color.BLACK);

        JLabel stats = new JLabel(
                "Income: ₹" + m.getTotalIncome() +
                " | Expense: ₹" + m.getTotalExpense(),
                JLabel.CENTER
        );

        stats.setForeground(Color.WHITE);
        stats.setFont(new Font("Arial", Font.BOLD, 16));

        DefaultPieDataset pie = new DefaultPieDataset();
        DefaultCategoryDataset bar = new DefaultCategoryDataset();

        for (Expense e : m.getAll()) {
            if (e.getType().equals("Expense")) {

                // 🔥 FIX: HANDLE KEY PROPERLY
                try {
                    Number val = pie.getValue(e.getCategory());
                    pie.setValue(e.getCategory(), val.doubleValue() + e.getAmount());
                } catch (Exception ex) {
                    pie.setValue(e.getCategory(), e.getAmount());
                }

                bar.addValue(e.getAmount(), "Amount", e.getCategory());
            }
        }

        JFreeChart pieChart = ChartFactory.createPieChart("Expenses", pie, true, true, false);
        JFreeChart barChart = ChartFactory.createBarChart("Bar Chart", "Category", "Amount", bar);

        JPanel charts = new JPanel(new GridLayout(1, 2));
        charts.add(new ChartPanel(pieChart));
        charts.add(new ChartPanel(barChart));

        f.add(stats, BorderLayout.NORTH);
        f.add(charts, BorderLayout.CENTER);

        f.setVisible(true);
    }
}