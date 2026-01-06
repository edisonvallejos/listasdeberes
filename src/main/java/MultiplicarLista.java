import Vista.VistaListas;
import javax.swing.JOptionPane;

public class MultiplicarLista {
    
    int[] Lista1 = new int[5];
    int[] Lista2 = new int[5];
    int[] resultado = new int[5];
   
    VistaListas vista = new VistaListas();

    public MultiplicarLista() {
        vista.getBtnCalcular().addActionListener(e -> {
            ingresarNumeros();
        });
        vista.setVisible(true);
    }
    
    private void ingresarNumeros() {
        
        JOptionPane.showMessageDialog(vista, "Ingresa 5 números para la PRIMERA lista");
        //repite 5 veces
        for (int i = 0; i < 5; i++) {
            String input = JOptionPane.showInputDialog(vista, 
                "Número " + (i+1) + " para Lista1:");
            
            if (input == null) return;
            
            try {
                Lista1[i] = Integer.parseInt(input.trim());
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(vista, "Número inválido. Intenta de nuevo.");
                i--; 
            }
        }
        
        
        JOptionPane.showMessageDialog(vista, "Ahora ingresa 5 números para la SEGUNDA lista");
        
        for (int i = 0; i < 5; i++) {
            String input = JOptionPane.showInputDialog(vista, 
                "Número " + (i+1) + " para Lista2:");
            
            if (input == null) return;
            
            try {
                Lista2[i] = Integer.parseInt(input.trim());
                // Calcula los numeros en la misma posicion
                resultado[i] = Lista1[i] * Lista2[i];
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(vista, "Número inválido. Intenta de nuevo.");
                i--;
            }
        }
        
        
        mostrarResultados();//llama a mostar todo
    }
    
private void mostrarResultados() {
    String resultadosTexto = "";
    
    for (int i = 0; i < 5; i++) {
        
        resultado[i] = Lista1[i] * Lista2[i];
        
        // Verificar si es multiplo de 2
        boolean esMultiplo2 = (resultado[i] % 2 == 0);
        //verifica si es primo
        boolean esPrimo = esNumeroPrimo(resultado[i]);
        
        
        resultadosTexto += Lista1[i] + " × " + Lista2[i] + " = " + resultado[i];
        resultadosTexto += "  Múltiplo de 2: " + (esMultiplo2 ? "Sí" : "No");
        resultadosTexto += "    Primo: " + (esPrimo ? "Sí" : "No") + "\n";
        
        
    }
    
    vista.getTxtresultado().setText(resultadosTexto);
}


private boolean esNumeroPrimo(int numero) {
    // Si es menor o igual a 1, no es primo
    if (numero <= 1) {
        return false;
    }
    
    // El 2 es el único primo par
    if (numero == 2) {
        return true;
    }
    
    // Si es par y mayor que 2, no es primo
    if (numero % 2 == 0) {
        return false;
    }
    
    
    for (int i = 3; i <= numero / 2; i += 2) {
        if (numero % i == 0) {
            return false;
        }
    }
    
    return true;
}

public static void main(String[] args) {
        new MultiplicarLista();
    }


}
