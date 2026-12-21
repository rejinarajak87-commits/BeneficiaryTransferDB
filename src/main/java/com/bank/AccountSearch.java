
package com.bank;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class AccountSearch {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Account Number: ");
        String accountNumber = sc.nextLine();

        String sql = "SELECT * FROM accounts WHERE account_number = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, accountNumber);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println("\nAccount Found!");
                System.out.println("Account ID: " +
                        rs.getInt("account_id"));
                System.out.println("Account Number: " +
                        rs.getString("account_number"));
                System.out.println("Account Holder: " +
                        rs.getString("account_holder"));
                System.out.println("Balance: " +
                        rs.getBigDecimal("balance"));
            } else {
                System.out.println("Account not found!");
            }

        } catch (SQLException e) {
            System.out.println("Error searching account!");
            e.printStackTrace();
        }

        sc.close();
    }
}
