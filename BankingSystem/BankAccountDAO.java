package BankingSystem;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class BankAccountDAO {

    public void insertAccount(BankAccount a, String accountType) {

        try {
            Connection con = DBConnection.getConnection();

            String sql = "insert into bank_accounts values (?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, a.getAccountId());
            ps.setString(2, a.getCustomerName());
            ps.setString(3, accountType);
            ps.setDouble(4, a.getBalance());

            ps.executeUpdate();

            System.out.println("Account created successfully");

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void searchAccount(int accountId) {

        try {
            Connection con = DBConnection.getConnection();

            String sql = "select * from bank_accounts where accountId = ?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, accountId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                String type = rs.getString("accountType");
                double balance = rs.getDouble("balance");

                System.out.println("Account ID: " + rs.getInt("accountId"));
                System.out.println("Customer Name: " + rs.getString("customerName"));
                System.out.println("Account Type: " + type);
                System.out.println("Balance: " + balance);

                BankAccount account;

                if (type.equalsIgnoreCase("Savings")) {
                    account = new SavingsAccount(
                        rs.getInt("accountId"),
                        rs.getString("customerName"),
                        balance
                    );
                } else {
                    account = new CurrentAccount(
                        rs.getInt("accountId"),
                        rs.getString("customerName"),
                        balance
                    );
                }

                System.out.println("Interest: " + account.calculateInterest());

            } else {
                System.out.println("Account not found");
            }

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void deposit(int accountId, double amount) {

        try {
            Connection con = DBConnection.getConnection();

            String sql = "update bank_accounts set balance = balance + ? where accountId = ?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setDouble(1, amount);
            ps.setInt(2, accountId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Amount deposited successfully");
            } else {
                System.out.println("Account not found");
            }

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void withdraw(int accountId, double amount) {

        try {
            Connection con = DBConnection.getConnection();

            String sql = "update bank_accounts set balance = balance - ? where accountId = ? and balance >= ?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setDouble(1, amount);
            ps.setInt(2, accountId);
            ps.setDouble(3, amount);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Amount withdrawn successfully");
            } else {
                System.out.println("Insufficient balance or account not found");
            }

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
