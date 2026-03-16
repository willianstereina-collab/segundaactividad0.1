/*
* Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
*/


package Controlador;

/**
 *
 * @author willi 
 */

import Modelo.NumeroModelo;
import Vista.Vista;

public class PooTarea {

    public static void main(String[] args) {

        // Instanciar modelo y vista
        NumeroModelo modelo = new NumeroModelo();
        Vista vista = new Vista();

        // Pedir SOLO dos números
        int n1 = vista.pedirNumero("primer");
        int n2 = vista.pedirNumero("segundo");

        // Enviar datos al modelo
        modelo.setNumero1(n1);
        modelo.setNumero2(n2);

        // Ejecutar la lógica
        String resultado = modelo.compararNumeros();

        // Mostrar resultado
        vista.mostrarResultado(resultado);
    }
}