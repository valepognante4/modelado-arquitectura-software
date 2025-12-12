
package v.sistemagestionreservas;

public class Actividad {
    private int idActividad;
    private String nombre;
    private String descripcion;
    private String horario;
    private int capacidad;
    
    //Constructor vacío
    public Actividad() {
    }
    
    //Constructor con parámetros
    public Actividad(int idActividad, String nombre, String descripcion, String horario, int capacidad) {
        this.idActividad = idActividad;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.horario = horario;
        this.capacidad = capacidad;
    }
    
    public void consultarDisponibilidad(){
        //implementar lógica
    }
    
    //Getter y Setter
    public int getIdActividad() {
        return idActividad;
    }

    public void setIdActividad(int idActividad) {
        this.idActividad = idActividad;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getHorario() {
        return horario;
    }

    public void setHorario(String horario) {
        this.horario = horario;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(int capacidad) {
        this.capacidad = capacidad;
    }
    
}
