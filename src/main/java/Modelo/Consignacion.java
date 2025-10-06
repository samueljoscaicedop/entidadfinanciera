/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author smjcdevv
 */
public class Consignacion extends Transaccion {
    
    public boolean exitosa;

    public Consignacion(double monto, Cliente cuentaDestino, boolean exitosa) {
        super(monto, cuentaDestino); 
        this.exitosa = exitosa;
    }
}