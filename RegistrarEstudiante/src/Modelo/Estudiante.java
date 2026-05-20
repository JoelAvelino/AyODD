package Modelo;

public class Estudiante {
    
    private String nombre;
    private int numControl;
    private String carrera;
    private double promedio;
    
    public Estudiante(int numControl, String nombre, String carrera, double promedio){
        
        this.nombre = nombre;
        this.numControl = numControl;
        this.carrera = carrera;
        this.promedio = promedio;
        
    }
    
    public String getNombre(){
        return nombre;
    }
    public int getNumControl(){
        return numControl;
    }
    public String getCarrera(){
        return carrera;
    }
    public double getPromedio(){
        return promedio;
    }
}

