/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author smjcdevv
 */
public class Cliente {
    
    // Atributos PUBLICOS
    public String nombre;
    public String numeroCuenta;
    public double saldo;

    public Cliente(String nombre, String numeroCuenta, double saldo) {
        this.nombre = nombre;
        this.numeroCuenta = numeroCuenta;
        this.saldo = saldo;
    }

    // Métodos de negocio para la lógica de la cuenta:
    public void realizarReembolso(double cantidad) {
        // ... (lógica del reembolso) ...
    }

    public boolean realizarConsignacion(double cantidad) {
        // ... (lógica de la consignación) ...
        return true; // o false
    }

    public boolean realizarRetiro(double cantidad) {
        // ... (lógica del retiro) ...
        return true; // o false
    }
    
    public void mostrarInfo() {
        // ... (lógica de mostrar info) ...
    }
}

