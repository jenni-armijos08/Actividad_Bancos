/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espoch.bancos.Paquete2;

import ec.edu.espoch.bancos.Paquete3.CheckingAccount;

/**
 *
 * @author PERSONAL
 */
public class CheckingAccounts extends Accounts implements CheckingAccount {

    @Override
    public boolean deposit(float value) {

        return false;

    }

    @Override
    public boolean withdraw(float value) {

        return false;

    }

    @Override
    public boolean monthlyStatement() {

        return false;

    }

    @Override
    public void print() {
        
    }

    }
