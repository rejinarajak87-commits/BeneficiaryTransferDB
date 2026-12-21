
package com.bank;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class BeneficiaryService {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Your Account Number: ");
        String ownerAccount = sc.nextLine();

        System.out.print("Enter Beneficiary Account Number: ");
        String beneficiaryAccount = sc.nextLine();

        try (Connection con = DBConnection.getConnection()) {

            // Find owner's account
            int ownerId = 0;

            String ownerSQL =
                    "SELECT account_id FROM accounts WHERE UPPER(account_number) = UPPER(?)";

            try (PreparedStatement ps = con.prepareStatement(ownerSQL)) {
                ps.setString(1, ownerAccount);

                ResultSet rs = ps.executeQuery();

                if (rs.next()) {
                    ownerId = rs.getInt("account_id");
                } else {
                    System.out.println("Your account does not exist!");
                    return;
                }
            }

            // Find beneficiary's account
            int beneficiaryId = 0;
            String beneficiaryName = "";

            String beneficiarySQL =
                    "SELECT account_id, account_holder FROM accounts WHERE UPPER(account_number) = UPPER(?)";

            try (PreparedStatement ps = con.prepareStatement(beneficiarySQL)) {
                ps.setString(1, beneficiaryAccount);

                ResultSet rs = ps.executeQuery();

                if (rs.next()) {
                    beneficiaryId = rs.getInt("account_id");
                    beneficiaryName = rs.getString("account_holder");
                } else {
                    System.out.println("Beneficiary account does not exist!");
                    return;
                }
            }

            // Prevent adding own account
            if (ownerId == beneficiaryId) {
                System.out.println("You cannot add your own account!");
                return;
            }

            // Insert beneficiary
            String insertSQL =
                    "INSERT INTO beneficiaries (owner_account_id, beneficiary_account_id, beneficiary_name) VALUES (?, ?, ?)";

            try (PreparedStatement ps = con.prepareStatement(insertSQL)) {

                ps.setInt(1, ownerId);
                ps.setInt(2, beneficiaryId);
                ps.setString(3, beneficiaryName);

                ps.executeUpdate();

                System.out.println("\nBeneficiary added successfully!");
                System.out.println("Beneficiary Name: " + beneficiaryName);
                System.out.println("Beneficiary Account: " + beneficiaryAccount);
            }

        } catch (SQLException e) {
            if ("23505".equals(e.getSQLState())) {
                System.out.println("This beneficiary has already been added!");
            } else {
                System.out.println("Error adding beneficiary!");
                e.printStackTrace();
            }
        }

        sc.close();
    }
}
