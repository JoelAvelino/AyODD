package Modelo;

import java.time.LocalDate;

public class Bitacora {
    
    private LocalDate fecha;
    private String actividad;
    
    public Bitacora(LocalDate fecha, String actividad){
        this.fecha = fecha;
        this.actividad = actividad;
    }
    
    public LocalDate getFecha(){
        return fecha;
    }
    public String getActividad(){
        return actividad;
    }
    
}
