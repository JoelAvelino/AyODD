package Modelo;

import java.time.LocalDate;
import java.util.List;
import java.util.ArrayList;
import java.io.IOException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.util.StringJoiner;
import javax.swing.JOptionPane;

public class ProductoDAO {
    
    private String ruta = "registroProductos.txt";
    
    public void guardar(Producto p){
        
        String resultado = new StringJoiner(",")
                .add(String.valueOf(p.getFecha()))
                .add(p.getProducto())
                .add(String.valueOf(p.getCantidad()))
                .add(String.valueOf(p.getTotal()))
                .toString();
        
        try(BufferedWriter bw = new BufferedWriter(new FileWriter(ruta, true))){
            
            bw.write(resultado);
            bw.newLine();
            System.out.println("Archivo escrito con éxito");
            
        }catch(IOException error){
            JOptionPane.showMessageDialog(null, "Error al escribir el archivo");
        }
    }
    
    public List<Producto> listar(){
        List<Producto> listaProducto = new ArrayList<>();
        
        try(BufferedReader br = new BufferedReader(new FileReader(ruta))){
            String linea;
            while((linea = br.readLine())!= null){
                String datos[] = linea.split(",");
                
                LocalDate fecha = LocalDate.parse(datos[0]);
                String producto = datos[1];
                int cantidad = Integer.parseInt(datos[2]);
                double total = Double.parseDouble(datos[3]);
                
                System.out.println(new java.io.File("registroProductos.txt").getAbsolutePath());
                Producto informacion = new Producto(fecha, producto, cantidad, total);
                listaProducto.add(informacion);
                
            }
        }catch(IOException error){
            error.printStackTrace();
        }
        return listaProducto;
    }
    
}
