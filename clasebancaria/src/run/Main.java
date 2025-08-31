package run;

import models.BankAccount;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        BankAccount bankAccount = new BankAccount();

        bankAccount.holderName = "Jeyni Orozco";
        bankAccount.accountNumber = "123456789";
        bankAccount.balance = 10000;
        bankAccount.currency = "USD";
        bankAccount.bankName = "LAFISE";

        //Depositar y retirar
        bankAccount.deposit(3500);
        bankAccount.withdraw(500);

        System.out.println(bankAccount.mostrarDatos());

        JOptionPane.showMessageDialog(null, bankAccount.mostrarDatos());
    }
}
