
package com.bank;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AccountTest {

    public static void main(String[] args) {

        String sql = "SELECT * FROM accounts";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("========== BANK ACCOUNTS ==========");

            while (rs.next()) {
                System.out.println("Account ID: " +
                        rs.getInt("account_id"));

                System.out.println("Account Number: " +
                        rs.getString("account_number"));

                System.out.println("Account Holder: " +
                        rs.getString("account_holder"));

                System.out.println("Balance: " +
                        rs.getBigDecimal("balance"));

                System.out.println("--------------------------------");
            }

        } catch (SQLException e) {
            System.out.println("Error displaying accounts!");
            e.printStackTrace();
        }
    }
}
