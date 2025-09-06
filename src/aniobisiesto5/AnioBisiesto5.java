/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package aniobisiesto5;
/**
 * @author juanse
 * fecha: 05 de septiembre de 2025
 * Requerimiento: Ingresar un año y determinar si es bisiesto
 */
import javax.swing.JOptionPane;
public class AnioBisiesto5 {
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // ENTRADAS
        int anio = Integer.parseInt(JOptionPane.showInputDialog("Digite un año"));
        // PROCESOS Y SALIDAS
        if ((anio%4 == 0 && anio%100 != 0) || (anio%400 == 0)) {
            JOptionPane.showMessageDialog(null, anio + " es un año bisiesto.");
        } else {
            JOptionPane.showMessageDialog(null, anio + " no es un año bisiesto.");
        }
    } 
}
