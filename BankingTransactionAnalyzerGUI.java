import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class BankingTransactionAnalyzerGUI extends JFrame {

    ArrayList<Transaction> transactions = new ArrayList<>();

    DefaultTableModel tableModel;

    JTable table;

    JTextArea summaryArea;

    public BankingTransactionAnalyzerGUI() {

        setTitle("Banking Transaction Analyzer");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Sample transaction logs
String[] logs = {
        "TXN1001|DEPOSIT|5000",
        "TXN1002|WITHDRAW|15000",
        "TXN1003|DEPOSIT|25000",
        "TXN1004|TRANSFER|8000",
        "TXN1005|DEPOSIT|12000",
        "TXN1006|WITHDRAW|3000",
        "TXN1007|TRANSFER|22000",
        "TXN1008|DEPOSIT|18000",
        "TXN1009|WITHDRAW|9500",
        "TXN1010|TRANSFER|40000",
        "TXN1011|DEPOSIT|7600",
        "TXN1012|WITHDRAW|14500",
        "TXN1013|TRANSFER|27000",
        "TXN1014|DEPOSIT|32000",
        "TXN1015|WITHDRAW|6800"
};

        // Extract using substring()
        for (String data : logs) {

            int first = data.indexOf("|");
            int second = data.lastIndexOf("|");

            String transactionId = data.substring(0, first);

            String type = data.substring(first + 1, second);

            double amount =
                    Double.parseDouble(data.substring(second + 1));

            Transaction t =
                    new Transaction(transactionId, type, amount);

            transactions.add(t);
        }

        // Layout
        setLayout(new BorderLayout());

        // Title
        JLabel title =
                new JLabel("BANKING TRANSACTION ANALYZER", JLabel.CENTER);

        title.setFont(new Font("Arial", Font.BOLD, 24));

        add(title, BorderLayout.NORTH);

        // Table
        String[] columns = {
                "Transaction ID",
                "Type",
                "Amount"
        };

        tableModel = new DefaultTableModel(columns, 0);

        table = new JTable(tableModel);

        JScrollPane scrollPane = new JScrollPane(table);

        add(scrollPane, BorderLayout.CENTER);

        // Buttons Panel
        JPanel buttonPanel = new JPanel();

        JButton displayBtn =
                new JButton("Display All");

        JButton highValueBtn =
                new JButton("Transactions > 10000");

        JButton sortBtn =
                new JButton("Sort By Amount");

        JButton summaryBtn =
                new JButton("Summary");

        JButton searchBtn =
                new JButton("Search Deposits");

        buttonPanel.add(displayBtn);
        buttonPanel.add(highValueBtn);
        buttonPanel.add(sortBtn);
        buttonPanel.add(summaryBtn);
        buttonPanel.add(searchBtn);

        add(buttonPanel, BorderLayout.SOUTH);

        // Summary Area
        summaryArea = new JTextArea(8, 20);

        summaryArea.setEditable(false);

        summaryArea.setFont(new Font("Monospaced", Font.PLAIN, 14));

        add(new JScrollPane(summaryArea), BorderLayout.EAST);

        // Button Actions

        // Display All
        displayBtn.addActionListener(e -> displayTransactions(transactions));

        // High Value
        highValueBtn.addActionListener(e -> {

            ArrayList<Transaction> highValue =
                    new ArrayList<>();

            for (Transaction t : transactions) {

                if (t.getAmount() > 10000) {

                    highValue.add(t);
                }
            }

            displayTransactions(highValue);
        });

        // Sort
        sortBtn.addActionListener(e -> {

            Collections.sort(transactions,
                    new Comparator<Transaction>() {

                        @Override
                        public int compare(Transaction t1,
                                           Transaction t2) {

                            return Double.compare(
                                    t1.getAmount(),
                                    t2.getAmount()
                            );
                        }
                    });

            displayTransactions(transactions);

            JOptionPane.showMessageDialog(
                    this,
                    "Transactions Sorted Successfully!"
            );
        });

        // Summary
        summaryBtn.addActionListener(e -> showSummary());

        // Search Deposits
        searchBtn.addActionListener(e -> {

            ArrayList<Transaction> deposits =
                    new ArrayList<>();

            for (Transaction t : transactions) {

                if (t.getType().equals("DEPOSIT")) {

                    deposits.add(t);
                }
            }

            displayTransactions(deposits);
        });

        // Initially display all
        displayTransactions(transactions);
    }

    // Display transactions in table
    public void displayTransactions(
            ArrayList<Transaction> list) {

        tableModel.setRowCount(0);

        for (Transaction t : list) {

            Object[] row = {
                    t.getTransactionId(),
                    t.getType(),
                    "₹" + t.getAmount()
            };

            tableModel.addRow(row);
        }
    }

    // Show summary
    public void showSummary() {

        double total = 0;

        double highest = 0;

        Transaction highestTransaction = null;

        int deposits = 0;

        int withdraws = 0;

        int transfers = 0;

        for (Transaction t : transactions) {

            total += t.getAmount();

            if (t.getAmount() > highest) {

                highest = t.getAmount();

                highestTransaction = t;
            }

            switch (t.getType()) {

                case "DEPOSIT":
                    deposits++;
                    break;

                case "WITHDRAW":
                    withdraws++;
                    break;

                case "TRANSFER":
                    transfers++;
                    break;
            }
        }

        String summary =
                "===== TRANSACTION SUMMARY =====\n\n" +

                "Total Transactions : " +
                transactions.size() + "\n\n" +

                "Total Amount : ₹" +
                total + "\n\n" +

                "Deposits : " +
                deposits + "\n" +

                "Withdrawals : " +
                withdraws + "\n" +

                "Transfers : " +
                transfers + "\n\n" +

                "Highest Transaction:\n" +

                highestTransaction;

        summaryArea.setText(summary);
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            new BankingTransactionAnalyzerGUI().setVisible(true);
        });
    }
}