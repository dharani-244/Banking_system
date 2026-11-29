import java.sql.*;

public class BankAccountDAO {

    // INSERT
    public void insertAccount(BankAccount acc,
                              String accountType) {

        String sql =
        "INSERT INTO bank_accounts VALUES(?,?,?,?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, acc.getAccountId());
            ps.setString(2, acc.getCustomerName());
            ps.setString(3, accountType);
            ps.setDouble(4, acc.getBalance());

            ps.executeUpdate();

            System.out.println("Account Created");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // SEARCH ACCOUNT
    public void searchAccount(int id) {

        String sql =
        "SELECT * FROM bank_accounts WHERE accountId=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                System.out.println("\nAccount Details");

                System.out.println("Account ID : "
                        + rs.getInt("accountId"));

                System.out.println("Customer Name : "
                        + rs.getString("customerName"));

                System.out.println("Account Type : "
                        + rs.getString("accountType"));

                System.out.println("Balance : "
                        + rs.getDouble("balance"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // DEPOSIT
    public void deposit(int id, double amount) {

        String sql =
        "UPDATE bank_accounts SET balance=balance+? WHERE accountId=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDouble(1, amount);
            ps.setInt(2, id);

            ps.executeUpdate();

            System.out.println("Amount Deposited");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // WITHDRAW
    public void withdraw(int id, double amount) {

        String sql =
        "UPDATE bank_accounts SET balance=balance-? WHERE accountId=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDouble(1, amount);
            ps.setInt(2, id);

            ps.executeUpdate();

            System.out.println("Amount Withdrawn");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}