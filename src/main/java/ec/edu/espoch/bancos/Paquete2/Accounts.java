/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espoch.bancos.Paquete2;

import ec.edu.espoch.bancos.Paquete1.Account;

/**
 *
 * @author PERSONAL
 */
public class Accounts {

    public boolean Deposit(Account account, float value) {
        float balance = account.getBalance() + value;
        account.setBalance(balance);
        return true;

    }

    public boolean Withdraw(float value) {

        return true;

    }

    public float calculateInteres() {

        return 0;

    }

    public boolean MonthlyStatement() {

        return true;

    }

    public void print(Account account) {
        System.out.println("Saldo" + account.getBalance());
        System.out.println("Numero Deposito:" + account.getNumberDeposit());

    }

    protected int numberWithdrawals = 0;
    protected float annualInterestRate;
    protected float monthlyFee = 0;
}
