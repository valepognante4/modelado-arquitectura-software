
package solucionsingleton;

public class Logger { 
    //Atributo estático privado que guardará la única instancia  de la clase 
    private static Logger instancia; 
     
    //Constructor privado 
    //Se declara privado para impedir que otras clases  creen  objetos con "new" 
    private Logger(){ 
        System.out.println("Instancia de Logger creada"); 
    } 
    
 
    //Método de acceso public y estático (punto de entrada al Singleton) 
    /*Devuelve siempre la misma instancia: si no existe, la crea; 
     si ya existe, retorna la misma referencia.*/ 
    public static Logger getInstance(){ 
        if(instancia==null){//Verifica si aún no se creó 
            instancia=new Logger();//Crea la única instancia 
        } 
        return instancia;//Retorna la instancia única 
    } 
 
    //Método de la clase para registrar mensajes 
    public void log(String mensaje){ 
        System.out.println("Log: "+mensaje);  
    } 
 
}
