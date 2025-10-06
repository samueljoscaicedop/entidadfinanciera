/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

public class Transaccion {


    public double monto;
    public Cliente cuenta;


    public Transaccion(double monto, Cliente cuenta) {
        this.monto = monto;
        this.cuenta = cuenta;
    }
}
