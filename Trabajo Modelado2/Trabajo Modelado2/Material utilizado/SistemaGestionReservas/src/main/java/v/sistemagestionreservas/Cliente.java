
package v.sistemagestionreservas;

import java.util.ArrayList;
import java.util.List;

public class Cliente extends Usuario{
    private String membresia;
    private List<Reserva> historialReservas;

    
    //Constructor vacío
    public Cliente(){
       historialReservas=new ArrayList<>(); 
    }

    public Cliente(String membresia, int idUsuario, String nombre, String apellido, java.util.Date fechaNacimiento, String email, String telefono, String username, String password) {
        super(idUsuario, nombre, apellido, fechaNacimiento, email, telefono, username, password);
        this.membresia = membresia;
        this.historialReservas=new ArrayList();
    }
    
    public void reservarTurno(Reserva reserva){
        historialReservas.add(reserva);
        //implementar lógica de reserva
    }
    
    public void cancelarReserva(Reserva reserva){
       //implementar lógica de cancelación 
    }
    
    public List<Reserva> consultarHistorial(){
        return historialReservas;
        
    }

    //Getter y Setter
    public String getMembresia() {
        return membresia;
    }

    public void setMembresia(String membresia) {
        this.membresia = membresia;
    }
    
    public List<Reserva> getHistorialReservas(){
        return historialReservas;
    }
    
    public void setHistorialReservas(List<Reserva> historialReservas) {
        this.historialReservas = historialReservas;
    }
    
}
