import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;

public class BankingTransactionAnalyzer {

    public static void main(String[] args) {

        ArrayList<Transaction> transactions = new ArrayList<>();

        // JDBC DAO Object
        TransactionDAO dao = new TransactionDAO();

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

            String transactionId =
                    data.substring(0, first);

            String type =
                    data.substring(first + 1, second);

            double amount =
                    Double.parseDouble(
                            data.substring(second + 1)
                    );

            // Create Transaction Object
            Transaction t =
                    new Transaction(
                            transactionId,
                            type,
                            amount
                    );

            // Store in ArrayList
            transactions.add(t);

            // Insert into MySQL Database
            dao.insertTransaction(t);
        }

        // Display Database Records
        dao.displayTransactions();

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n======================================");
            System.out.println("     BANKING TRANSACTION ANALYZER");
            System.out.println("======================================");

            System.out.println("1. Display All Transactions");
            System.out.println("2. Display Transactions > ₹10000");
            System.out.println("3. Sort Transactions by Amount");
            System.out.println("4. Search By Transaction Type");
            System.out.println("5. Transaction Summary");
            System.out.println("6. Exit");

            System.out.print("\nEnter your choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    displayAllTransactions(transactions);
                    break;

                case 2:
                    displayHighValueTransactions(transactions);
                    break;

                case 3:
                    sortTransactions(transactions);
                    break;

                case 4:
                    searchByType(transactions, sc);
                    break;

                case 5:
                    showSummary(transactions);
                    break;

                case 6:
                    System.out.println("\nExiting Program...");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }

    // Display all transactions
    public static void displayAllTransactions(
            ArrayList<Transaction> transactions) {

        System.out.println("\n--------------------------------------");

        System.out.println("ALL TRANSACTIONS");

        System.out.println("--------------------------------------");

        for (Transaction t : transactions) {

            System.out.println(t);
        }
    }

    // Display transactions greater than 10000
    public static void displayHighValueTransactions(
            ArrayList<Transaction> transactions) {

        System.out.println("\n--------------------------------------");

        System.out.println("TRANSACTIONS GREATER THAN ₹10000");

        System.out.println("--------------------------------------");

        boolean found = false;

        for (Transaction t : transactions) {

            if (t.getAmount() > 10000) {

                System.out.println(t);

                found = true;
            }
        }

        if (!found) {

            System.out.println(
                    "No High Value Transactions Found."
            );
        }
    }

    // Sort using Comparator
    public static void sortTransactions(
            ArrayList<Transaction> transactions) {

        Collections.sort(
                transactions,

                new Comparator<Transaction>() {

                    @Override
                    public int compare(
                            Transaction t1,
                            Transaction t2) {

                        return Double.compare(
                                t1.getAmount(),
                                t2.getAmount()
                        );
                    }
                });

        System.out.println(
                "\nTransactions Sorted Successfully!"
        );

        displayAllTransactions(transactions);
    }

    // Search by transaction type
    public static void searchByType(
            ArrayList<Transaction> transactions,
            Scanner sc) {

        System.out.print(
                "\nEnter Transaction Type "
                        + "(DEPOSIT/WITHDRAW/TRANSFER): "
        );

        String type =
                sc.next().toUpperCase();

        boolean found = false;

        System.out.println("\nMatching Transactions:");

        for (Transaction t : transactions) {

            if (t.getType().equals(type)) {

                System.out.println(t);

                found = true;
            }
        }

        if (!found) {

            System.out.println(
                    "No Transactions Found."
            );
        }
    }

    // Transaction Summary
    public static void showSummary(
            ArrayList<Transaction> transactions) {

        double total = 0;

        double highest = 0;

        int deposits = 0;

        int withdraws = 0;

        int transfers = 0;

        Transaction highestTransaction = null;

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

        System.out.println("\n======================================");

        System.out.println("TRANSACTION SUMMARY");

        System.out.println("======================================");

        System.out.println(
                "Total Transactions : "
                        + transactions.size()
        );

        System.out.println(
                "Total Amount        : ₹"
                        + total
        );

        System.out.println("\nTransaction Counts:");

        System.out.println(
                "Deposits            : "
                        + deposits
        );

        System.out.println(
                "Withdrawals         : "
                        + withdraws
        );

        System.out.println(
                "Transfers           : "
                        + transfers
        );

        System.out.println("\nHighest Transaction:");

        System.out.println(highestTransaction);
    }
}