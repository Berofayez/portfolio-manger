package com.pluralsight;

import com.pluralsight.finance.*;

import java.util.ArrayList;
public class FinanceApplication {
    static void main() {
        BankAccount account1 = new BankAccount("Pam","123", 12500);
        Valuable account2 = new BankAccount( "Gary", "456", 1500);
// try to deposit money into both accounts -> not working for Valuable
        account1.deposit(100);
        account2.getValue();


        Portfolio portfolio = new Portfolio("life", "Abeer");

        portfolio.add(new House("A", 12, 2010, 2000, 2));
        portfolio.add(new House("B", 12, 2010, 1000, 2));
        portfolio.add(new Gold("ring", 100, 200));

        System.out.println("The Least valuable asset is " + portfolio.getLeastValuable());
        System.out.println("The Most valuable asset is " + portfolio.getMostValuable());
    }
}
