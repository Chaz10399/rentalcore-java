package repository;

import model.UserAccount;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UserRepository {
    private Connection connection;

    public UserRepository() {
        try {
            // Load MySQL JDBC driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Connect to XAMPP MySQL (database: test_db, user: root, no password)
            connection = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/rentalcore",
                    "root",
                    ""
            );
            System.out.println("✅ Database connected successfully!");
        }
        catch (Exception e){
            e.printStackTrace();
        }
    }
    public boolean checkIfExist(String email){
        String checkSql = "SELECT COUNT(*) FROM accounts WHERE email = ?";

            try(PreparedStatement checkStmt = connection.prepareStatement(checkSql)) {
                checkStmt.setString(1, email);

                try(ResultSet rs = checkStmt.executeQuery()) {
                    rs.next();
                    return rs.getInt(1) > 0;
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        return false;
    }
    // Add New User
    public void addUserAccount(UserAccount account) {
        String sql = "INSERT INTO accounts (id, email, password, role, is_active, created_at, updated_at) VALUES (?,?,?,?,?,?,?)";

        if (checkIfExist(account.getAccountEmail())) {
            System.out.println("Account already exists!");
            return;
        }
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setInt(1, account.getAccountId());
            stmt.setString(2, account.getAccountEmail());
            stmt.setString(3, account.getAccountPassword());
            stmt.setString(4, account.getAccountRole());
            stmt.setBoolean(5, account.getAccountIsActive());
            stmt.setDate(6, java.sql.Date.valueOf(account.getAccountCreatedAt()));
            stmt.setDate(7, java.sql.Date.valueOf(account.getAccountUpdatedAt()));
            stmt.executeUpdate();

            System.out.println("✅ UserAccount added successfully: " + account);
        } catch (Exception e){
            e.printStackTrace();
        }
    }

    public List<UserAccount> getAllUserAccount(){
        String sql = "SELECT * FROM accounts";
        List<UserAccount> accounts = new ArrayList<>();

        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)){
            while (rs.next()){
                UserAccount account = new UserAccount(
                        rs.getInt("id"),
                        rs.getString("email"),
                        rs.getString("password"),
                        rs.getString("role"),
                        rs.getBoolean("is_active"),
                        rs.getDate("created_at").toLocalDate(),
                        rs.getDate("updated_at").toLocalDate());
                accounts.add(account);
            }
        }catch (Exception e){
            e.printStackTrace();
        }
        return accounts;
    }
}
