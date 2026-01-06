
import javax.swing.JOptionPane;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author DELL
 */
public class septimoejercicio {
    public static void main (String [] args){
        
        int[] lista1 = new int[5];
        int[] lista2 = new int[5];
       

        // Leer lista1
        for (int i = 0; i < 5; i++) {
            String input = JOptionPane.showInputDialog("Ingrese valor " + (i + 1) + " para lista1:");
            lista1[i] = Integer.parseInt(input);
        }

        // Leer lista2
        for (int i = 0; i < 5; i++) {
            String input = JOptionPane.showInputDialog("Ingrese valor " + (i + 1) + " para lista2:");
            lista2[i] = Integer.parseInt(input);
        }

        // Calcular la suma total
        int sumaTotal = 0;
        for (int i = 0; i < 5; i++) {
            sumaTotal += lista1[i];
            sumaTotal += lista2[i];
        }

        // Imprimir resultado en consola
        System.out.println("La suma total (lista1 + lista2) es: " + sumaTotal);
        
    }
}

