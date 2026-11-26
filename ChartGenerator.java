import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartFrame;
import org.jfree.chart.JFreeChart;

import org.jfree.data.general.DefaultPieDataset;
import org.jfree.data.category.DefaultCategoryDataset;

public class ChartGenerator {

    public static void showPie(ExpenseManager m) {
        DefaultPieDataset d = new DefaultPieDataset();

        for (Expense e : m.getAll()) {
            if (e.getType().equals("Expense")) {
                d.setValue(e.getCategory(), e.getAmount());
            }
        }

        JFreeChart chart = ChartFactory.createPieChart("Expenses", d, true, true, false);
        show(chart);
    }

    public static void showBar(ExpenseManager m) {
        DefaultCategoryDataset d = new DefaultCategoryDataset();

        for (Expense e : m.getAll()) {
            if (e.getType().equals("Expense")) {
                d.addValue(e.getAmount(), "Amount", e.getCategory());
            }
        }

        JFreeChart chart = ChartFactory.createBarChart("Bar Chart", "Category", "Amount", d);
        show(chart);
    }

    static void show(JFreeChart chart) {
        ChartFrame f = new ChartFrame("Chart", chart);
        f.setSize(500, 400);
        f.setVisible(true);
    }
}