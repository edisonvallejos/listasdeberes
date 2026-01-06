
import java.util.ArrayList;
import java.util.Random;


public class Listasejemplo {

    public static void main(String[] args) {
        
        //Realizar un programa que inicialice una lista con 10 valores aleatorios
        //del (1 al 10) y posteriormente muestre en pantalla
        //cada elemento  de la lista junto con su cuadrado u su cubo
        
        //Crear un objeto Random para generar números aleatorios
        Random random = new Random();
        // Crear una lista para almacenar los 10 valores aleatorios
        ArrayList<Integer> lista = new ArrayList<>();
        for (int i = 0; i < 10; i ++){
            // nextInt(10) genera números de 0 a 9, por eso sumamos 1
            int numeroAleatorio = random.nextInt(10) + 1;
            lista.add(numeroAleatorio);
        }
        // Recorrer la lista y mostrar cada elemento con su cuadrado y cubo
        for (int numero : lista){
            int cuadrado = numero * numero;
            int cubo = numero * numero * numero;
            
            System.out.println("numero: " + numero + "\tcuadrado: " + cuadrado + "\tcubo: " + cubo);
            
        }
        
        
        
        
    }
    
    
    
    
    
    
}
