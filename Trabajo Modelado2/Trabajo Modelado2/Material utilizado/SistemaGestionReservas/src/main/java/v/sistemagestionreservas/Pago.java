
package v.sistemagestionreservas;

public class Pago {
    private int idPago;
    private double monto;
    private java.util.Date fechaPago;
    private String metodo;
    private String estado;

    //Constructor vacío
    public Pago() {
    }

    public Pago(int idPago, double monto, java.util.Date fechaPago, String metodo, String estado) {
        this.idPago = idPago;
        this.monto = monto;
        this.fechaPago = fechaPago;
        this.metodo = metodo;
        this.estado = estado;
    }
    
    public void registrarPago(){
        //implementar lógica
    }
    
    public void verificarPago(){
        //implementar lógica
    }
    
    //Getter y Setter
    public int getIdPago() {
        return idPago;
    }

    public void setIdPago(int idPago) {
        this.idPago = idPago;
    }

    public double getMonto() {
        return monto;
    }

    public void setMonto(double monto) {
        this.monto = monto;
    }

    public java.util.Date getFechaPago() {
        return fechaPago;
    }

    public void setFechaPago(java.util.Date fechaPago) {
        this.fechaPago = fechaPago;
    }

    public String getMetodo() {
        return metodo;
    }

    public void setMetodo(String metodo) {
        this.metodo = metodo;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
   
}
