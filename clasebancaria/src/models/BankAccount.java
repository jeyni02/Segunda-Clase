package models;

public class BankAccount {

    public String holderName;
    public String accountNumber;
    public double balance;
    public String currency;
    public String bankName;

    //Método para depositar dinero
    public void deposit(double amount){
        if(amount > 0){
            balance += amount;
        }
    }

    //Método para retirar dinero
    public void withdraw(double amount){
        if(amount > 0 && amount <= balance){
            balance -= amount;
        }
    }

    public String mostrarDatos() {
        return "Titular: " + holderName +
                "\nNúmero de cuenta: " + accountNumber +
                "\nSaldo: " + balance +
                "\nDivisa: " + currency +
                "\nBanco: " + bankName;
    }
}
