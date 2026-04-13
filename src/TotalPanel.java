import javax.swing.*;
import java.awt.*;

public class TotalPanel extends JPanel {

  private double total = 0;
  private JLabel totalLabel;

  public TotalPanel() {
    setLayout(new BorderLayout());
    setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
    setBackground(Color.WHITE);

    totalLabel = new JLabel("Total: 0.00");
    totalLabel.setFont(new Font("SansSerif", Font.BOLD, 16));

    add(totalLabel, BorderLayout.EAST);
  }

  public void updateTotal(double amount) {
    total += amount;
    totalLabel.setText(String.format("Total: %.2f", total));
  }

  public void reset() {
    total = 0;
    totalLabel.setText("Total: 0.00");
  }
}