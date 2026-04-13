
import javax.swing.*;
import java.awt.*;
import java.util.List;

public class MainFrame extends JFrame {

  private ExpenseTable expenseTable;
  private TotalPanel totalPanel;
  private InputPanel inputPanel;

  public MainFrame() {
    setTitle("Expense Tracker");
    setSize(400, 600);
    setDefaultCloseOperation(EXIT_ON_CLOSE);
    setLayout(new BorderLayout());

    expenseTable = new ExpenseTable();
    totalPanel = new TotalPanel();
    inputPanel = new InputPanel(this);

    add(createHeader(), BorderLayout.NORTH);
    add(expenseTable.getScrollPane(), BorderLayout.CENTER);

    JPanel bottomContainer = new JPanel(new BorderLayout());
    bottomContainer.add(inputPanel, BorderLayout.NORTH);
    bottomContainer.add(totalPanel, BorderLayout.SOUTH);

    add(bottomContainer, BorderLayout.SOUTH);

    refreshTable();

    setLocationRelativeTo(null);
    setVisible(true);
  }

  private JPanel createHeader() {
    JPanel header = new JPanel();
    header.setBackground(new Color(52, 152, 219));
    header.setPreferredSize(new Dimension(400, 60));

    JLabel title = new JLabel("Expense Tracker");
    title.setForeground(Color.WHITE);
    title.setFont(new Font("SansSerif", Font.BOLD, 18));

    header.add(title);
    return header;
  }

  public void addExpense(double amount, String category) {
    FileService.saveExpense(amount, category);
    refreshTable();
  }

  public void deleteSelectedExpense() {
    int selectedRow = expenseTable.getSelectedRow();
    if (selectedRow == -1) {
      JOptionPane.showMessageDialog(this, "Select a row to delete");
      return;
    }

    expenseTable.removeRow(selectedRow);

    List<Object[]> all = expenseTable.getAllData();
    FileService.saveAll(all);

    refreshTable();
  }

  public void refreshTable() {
    expenseTable.clear();
    totalPanel.reset();

    for (Object[] row : FileService.loadExpenses()) {
      double amount = (double) row[0];
      String category = (String) row[1];

      expenseTable.addExpense(amount, category);
      totalPanel.updateTotal(amount);
    }
  }
}
