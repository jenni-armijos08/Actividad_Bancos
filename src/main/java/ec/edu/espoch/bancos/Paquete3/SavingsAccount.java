/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package ec.edu.espoch.bancos.Paquete3;

/**
 *
 * @author PERSONAL
 */
public interface SavingsAccount {

    public Boolean deposited(float vaule);

    public Boolean withdraw(float vaule);

    public Boolean monthlyStatement();

    public void print();

}
