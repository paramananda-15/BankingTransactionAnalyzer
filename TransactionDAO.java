import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class TransactionDAO {

    // Insert transaction into database
    public void insertTransaction(Transaction t) {

        try {

            Connection con =
                    DBConnection.getConnection();

            String query =
                    "INSERT INTO transactions VALUES (?, ?, ?)";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setString(1, t.getTransactionId());

            ps.setString(2, t.getType());

            ps.setDouble(3, t.getAmount());

            ps.executeUpdate();

            System.out.println(
                    "Inserted: "
                    + t.getTransactionId()
            );

            con.close();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    // Display database transactions
    public void displayTransactions() {

        try {

            Connection con =
                    DBConnection.getConnection();

            String query =
                    "SELECT * FROM transactions";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ResultSet rs =
                    ps.executeQuery();

            System.out.println(
                    "\n===== DATABASE TRANSACTIONS ====="
            );

            while (rs.next()) {

                System.out.println(
                        rs.getString("transactionId")
                                + " | "
                                + rs.getString("type")
                                + " | ₹"
                                + rs.getDouble("amount")
                );
            }

            con.close();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}