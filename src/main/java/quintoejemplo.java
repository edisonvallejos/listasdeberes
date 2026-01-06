/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author DELL
 */
public class quintoejemplo {
    public static void main(String[] args){
        
         int[] lista = new int[10];

        // Llenar con números aleatorios entre 0 y 99
        for (int i = 0; i < lista.length; i++) {
            lista[i] = (int) (Math.random() * 100);
        }

        // Mostrar el arreglo original
        System.out.print("Original: ");
        for (int i = 0; i < lista.length; i++) {
            System.out.print(lista[i] + " ");
        }
        System.out.println();

        // Ordenar de menor a mayor
        for (int i = 0; i < lista.length - 1; i++) {
            for (int j = 0; j < lista.length - 1 - i; j++) {
                if (lista[j] > lista[j + 1]) {
                    // Intercambiar
                    int temp = lista[j];
                    lista[j] = lista[j + 1];
                    lista[j + 1] = temp;
                }
            }
        }

        // Mostrar el arreglo ordenado
        System.out.print("Ordenado: ");
        for (int i = 0; i < lista.length; i++) {
            System.out.print(lista[i] + " ");
        }
        System.out.println();
        
    }
}
