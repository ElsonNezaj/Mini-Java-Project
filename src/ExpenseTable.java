import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.ArrayList;
import java.util.List;

public class ExpenseTable {

  private JTable table;
  private DefaultTableModel model;
  private JScrollPane scrollPane;

  public ExpenseTable() {
    String[] cols = { "Amount", "Category" };
    model = new DefaultTableModel(cols, 0);
    table = new JTable(model);

    table.setRowHeight(28);
    table.setShowGrid(false);

    scrollPane = new JScrollPane(table);
  }

  public void addExpense(double amount, String category) {
    model.addRow(new Object[] { amount, category });
  }

  public void removeRow(int rowIndex) {
    model.removeRow(rowIndex);
  }

  public int getSelectedRow() {
    return table.getSelectedRow();
  }

  public List<Object[]> getAllData() {
    List<Object[]> list = new ArrayList<>();
    for (int i = 0; i < model.getRowCount(); i++) {
      list.add(new Object[] { model.getValueAt(i, 0), model.getValueAt(i, 1) });
    }
    return list;
  }

  public void clear() {
    model.setRowCount(0);
  }

  public JScrollPane getScrollPane() {
    return scrollPane;
  }
}
