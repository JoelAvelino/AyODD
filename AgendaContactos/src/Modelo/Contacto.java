
package Modelo;

public class Contacto {
    
    private String nombre;
    private long telefono;
    private String email;
    
    public Contacto(String nombre, long telefono, String email){
        
        this.nombre = nombre;
        this.telefono = telefono;
        this.email = email;
        
    }
    
    public String getNombre(){
        return nombre;
    }
    public long getTelefono(){
        return telefono;
    }
    public String getEmail(){
        return email;
    }
}
