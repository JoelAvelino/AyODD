package Modelo;

import java.time.LocalDate;

public class Asistencia {
    
    private String nombre;
    private LocalDate fecha;
    private boolean estado;
    
    public Asistencia(String nombre, LocalDate fecha, boolean estado){
        this.nombre = nombre;
        this.fecha = fecha;
        this.estado = estado;
    }
    
    public String getNombre(){
        return nombre;
    }
    public LocalDate getFecha(){
        return fecha;
    }
    public boolean isEstado(){
        return estado;
    }
    
}
