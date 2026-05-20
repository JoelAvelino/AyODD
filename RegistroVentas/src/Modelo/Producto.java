package Modelo;
import java.time.LocalDate;

public class Producto {
    
    private LocalDate fecha;
    private String producto;
    private int cantidad;
    private double total;
         
    
    public Producto(LocalDate fecha, String producto,int cantidad, double total ){
        this.fecha = fecha;
        this.producto = producto;
        this.cantidad = cantidad;
        this.total = total;
    }
        
        public LocalDate getFecha(){
            return fecha;
        }
        public String getProducto(){
            return producto;
        }
        public int getCantidad(){
            return cantidad;
        }
        public double getTotal(){
            return total;
        }
      
}
