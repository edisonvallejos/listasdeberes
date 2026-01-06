
import javax.swing.JOptionPane;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author DELL
 */
public class ejemplotres {
    public static void main(String[] args){
        double [] notas = new double[5];
        double prom=0;
        double max = 0;
        double min = 0;
        
        for (int i = 0; i< notas.length; i++){
            notas[i]=Double.parseDouble(JOptionPane.showInputDialog("ingrese las notas"));
        }
        for (double i: notas){
            prom+=(1)/notas.length;
            
        }
    }
}
