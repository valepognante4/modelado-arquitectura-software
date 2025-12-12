
package solucionsingleton;

public class SolucionSingleton {

    public static void main(String[] args) {
        //Ambas llamadas devuelven la misma instancia 
        Logger log1 = Logger.getInstance(); 
        Logger log2 = Logger.getInstance(); 
 
        //Se utiliza el método log() 
        log1.log("Primer mensaje"); 
        log2.log("Segundo mensaje"); 
 
        //Verificación: ambas referencias apuntan al mismo objeto 
        System.out.println(log1 == log2);//true→misma instancia
    }
    
}
