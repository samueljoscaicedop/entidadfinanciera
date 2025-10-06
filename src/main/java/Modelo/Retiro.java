/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author smjcdevv
 */
public class Retiro extends Transaccion {
    
    public boolean exitoso;

    public Retiro(double monto, Cliente cuentaOrigen, boolean exitoso) {
        super(monto, cuentaOrigen); 
        this.exitoso = exitoso;
    }
}
