
import javax.swing.JOptionPane;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author DELL
 */
public class cuartoejemplo {
    public static void main(String[] args){
        
         int[] lista = new int[100]; // máximo 100 números
        int contador = 0;
        int numero = 0;

        for (int i = 0; i < lista.length; i++) {
            String input = JOptionPane.showInputDialog("Ingrese un número (negativo para terminar):");
            numero = Integer.parseInt(input);
            if (numero < 0) {
                break;
            }
            lista[i] = numero;
            contador++;
        }

        // Mostrar solo los números ingresados
        String resultado = "";
        for (int i = 0; i < contador; i++) {
            resultado += lista[i] + " ";
        }
        System.out.println("Números ingresados: " + resultado);
    }
        
    }

