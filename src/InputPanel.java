import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class InputPanel extends JPanel {

  private JTextField amountField;
  private JTextField categoryField;

  public InputPanel(MainFrame parent) {

    setLayout(new GridLayout(4, 1, 10, 10));
    setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
    setBackground(Color.WHITE);

    amountField = new JTextField();
    categoryField = new JTextField();

    JButton addButton = new JButton("+ Add Expense");
    addButton.setBackground(new Color(46, 204, 113));
    addButton.setForeground(Color.WHITE);
    addButton.addActionListener((ActionEvent e) -> {
      try {
        double amount = Double.parseDouble(amountField.getText());
        String category = categoryField.getText();

        parent.addExpense(amount, category);

        amountField.setText("");
        categoryField.setText("");

      } catch (NumberFormatException ex) {
        JOptionPane.showMessageDialog(this, "Invalid amount");
      }
    });

    JButton deleteButton = new JButton("🗑 Delete Selected");
    deleteButton.setBackground(new Color(231, 76, 60));
    deleteButton.setForeground(Color.WHITE);
    deleteButton.addActionListener(e -> parent.deleteSelectedExpense());

    add(amountField);
    add(categoryField);
    add(addButton);
    add(deleteButton);
  }
}