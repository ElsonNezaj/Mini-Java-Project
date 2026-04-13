import java.io.*;
import java.util.*;

public class FileService {

  private static final String FILE_NAME = "expenses.txt";

  public static void saveExpense(double amount, String category) {
    try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME, true))) {
      writer.write(amount + "," + category);
      writer.newLine();
    } catch (IOException e) {
      e.printStackTrace();
    }
  }

  public static List<Object[]> loadExpenses() {
    List<Object[]> list = new ArrayList<>();

    try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
      String line;
      while ((line = reader.readLine()) != null) {
        String[] parts = line.split(",");
        double amount = Double.parseDouble(parts[0]);
        String category = parts[1];
        list.add(new Object[] { amount, category });
      }
    } catch (IOException e) {

    }

    return list;
  }

  public static void saveAll(List<Object[]> data) {
    try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
      for (Object[] row : data) {
        writer.write(row[0] + "," + row[1]);
        writer.newLine();
      }
    } catch (IOException e) {
      e.printStackTrace();
    }
  }
}
