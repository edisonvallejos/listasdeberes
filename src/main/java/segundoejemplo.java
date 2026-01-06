
import javax.swing.JOptionPane;



public class segundoejemplo {
    public static void main(String[] args){
        
        
//        double[] ListaAleatoria = new double [10];
//        
//        //inicializar
//        for (int i = 0; i<=9; i++){
//            //auxiliares
//            double cuadrado=0;
//            double cubo=0;
//            //uso de numeros randomicos
//            ListaAleatoria[i]=Math.random()*10+1;
//            cuadrado = Math.pow(ListaAleatoria[i], 2);
//            cubo= Math.pow(ListaAleatoria[i], 3);
//            System.out.println("Posicion"+i+":"+ListaAleatoria[i]+"\n"+
//                    "el numero elevado al cuadrado es: "+ cuadrado + "\n"+
//                    "el numero elevado al cubo es: "+cubo);
//            
//            //pendiente que el numero sea entero, decimal
//            
//        }
            int n = 4;
            String [] listados = new String [5];
            String [] Listauno = new String [5];
            String [] listatres = new String [5];
    for(int i = 0; i <5 ; i++ ){
        Listauno[i] = JOptionPane.showInputDialog("ingrese una palabra");
        listados[n] = Listauno[i];
        n--;
        
        
    }
    
        int y=0;
        for (String puntero : Listauno) {
            
            String reversa = "";
            
            for (int i = puntero.length() - 1; i >= 0; i--){
                reversa += puntero.charAt(i);
                
               
            }
                
              
              listatres[y]=reversa;
                y++;   
            
            System.out.println("puntero:"+ puntero);
            
        }
        
        for (String puntero : listados) {
            System.out.println("puntero2:"+puntero);
            
        }
        
        for (String puntero : listatres) {
            System.out.println("puntero3:"+puntero);
            
        }
    
    
   
    
}
    
}
