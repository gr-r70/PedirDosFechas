/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

public class Day {

    private int dia1, mes1, ano1;
    private int dia2, mes2, ano2;

    public Day() {
    }

    public void setFecha1(int dia, int mes, int ano) {
        this.dia1 = dia;
        this.mes1 = mes;
        this.ano1 = ano;
    }

    public void setFecha2(int dia, int mes, int ano) {
        this.dia2 = dia;
        this.mes2 = mes;
        this.ano2 = ano;
    }

    public int diferenciaDias() {

        if (fechaValida(dia1, mes1) && fechaValida(dia2, mes2)) {

            int total1 = (ano1 * 360) + (mes1 * 30) + dia1;
            int total2 = (ano2 * 360) + (mes2 * 30) + dia2;

            if (total1 > total2) {
                return total1 - total2;
            }

            return total2 - total1;
        }

        return-1; 
    }

    private boolean fechaValida(int dia, int mes) {
        return dia >= 1 && dia <= 30 && mes >= 1 && mes <= 12;
    }
}
