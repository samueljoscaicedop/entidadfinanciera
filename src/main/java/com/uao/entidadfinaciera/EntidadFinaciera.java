/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.uao.entidadfinaciera;
import Modelo.Cliente;
/**
 *
 * @author smjcdevv
 */
public class EntidadFinaciera {

    public static void main(String[] args) {
        Cliente cliente1 = new Cliente("Juan Pérez", "123456789", 1500.0);

        cliente1.mostrarInfo();

        cliente1.realizarReembolso(50.0);


        cliente1.realizarConsignacion(200.0);
        
        cliente1.realizarRetiro(300.0);
        
        cliente1.realizarRetiro(5000.0);
    }
}
