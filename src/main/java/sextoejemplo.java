
import javax.swing.JOptionPane;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author DELL
 */
public class sextoejemplo {
    public static void main(String[] args){
        
          // Arreglos para nombres de meses y sus días
        String[] nombres = {"Enero", "Febrero", "Marzo", "Abril", "Mayo", "Junio",
                            "Julio", "Agosto", "Septiembre", "Octubre", "Noviembre", "Diciembre"};
        int[] dias = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};

        // Pedir número de mes
        String nmes = JOptionPane.showInputDialog("Ingrese el número del mes (1-12):");
        int mes = Integer.parseInt(nmes);

        // Validar rango
        if (mes >= 1 && mes <= 12) {
            System.out.println("Mes: " + nombres[mes - 1]);
            System.out.println("Días: " + dias[mes - 1]);
        } else {
             System.out.println("Número de mes inválido. Debe ser entre 1 y 12.");
        }
        
    }
}
