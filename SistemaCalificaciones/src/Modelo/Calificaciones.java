package Modelo;

public class Calificaciones {
    
    private String nombre;
    private String materia;
    private double calificacion;
    
    public Calificaciones(String nombre, String materia, double calificacion){
        
        this.nombre = nombre;
        this.materia = materia;
        this.calificacion = calificacion;
        
    }
    
    public String getNombre(){
        return nombre;
    }
    public String getMateria(){
        return materia;
    }
    public double getCalificacion(){
        return calificacion;
    }
    
}
