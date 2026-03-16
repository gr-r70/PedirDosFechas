/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package Controlador;

import Modelo.Day;
import Vista.Dia;


public class PedirDosFechas {

    public static void main(String[] args) {
        Day modelo = new Day ();
        Dia vista = new Dia ();
        int[] fecha1 = vista.pedirFecha("primera");
        int[] fecha2 = vista.pedirFecha("segunda");
        
        modelo.setFecha1(fecha1[0], fecha1[1], fecha1[2]);
        modelo.setFecha2(fecha2[0], fecha2[1], fecha2[2]);

        
        int diferencia=modelo.diferenciaDias();
        vista.mostrarDiferencia(diferencia);
        
    }
}
