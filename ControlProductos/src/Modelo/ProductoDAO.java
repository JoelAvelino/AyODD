package Modelo;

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
    
    private String ruta = "productos.txt";
    
    public void guardar(Producto p){
        
        try(BufferedReader br = new BufferedReader(new FileReader(ruta))){
            String linea;
            while((linea = br.readLine())!=null){
                
                String[] datos = linea.split(",");
                int existente = Integer.parseInt(datos[0]);
                
                if(existente == p.getId()){
                    JOptionPane.showMessageDialog(null,"Id ya registrado");
                    return;
                }
            }
            
        }catch(IOException ex){
            JOptionPane.showMessageDialog(null, "Datos Invalidos");
        }
        
        String resultado = new StringJoiner(",")
                .add(String.valueOf(p.getId()))
                .add(p.getNombre())
                .add(String.valueOf(p.getPrecio()))
                .add(String.valueOf(p.getCantidad()))
                .toString();
        
        try(BufferedWriter bw = new BufferedWriter(new FileWriter(ruta, true))){
            
            bw.write(resultado);
            bw.newLine();
            System.out.println("Archivo escrito con exito");
            
        }catch(IOException error){
          
            JOptionPane.showMessageDialog(null,"Error al escribir el archivo");
          
        }
    }
    
    public List<Producto> listar(){
        List<Producto> listaProducto = new ArrayList<>();
        
        try(BufferedReader br = new BufferedReader(new FileReader(ruta))){
            String linea;
            while((linea = br.readLine())!= null){
                String datos[] = linea.split(",");
                
                int id = Integer.parseInt(datos[0]);
                String nombre = datos[1];
                double precio = Double.parseDouble(datos[2]);
                int cantidad = Integer.parseInt(datos[3]);
                
                System.out.println(new java.io.File("productos.txt").getAbsolutePath());
                Producto informacion = new Producto(id, nombre,precio, cantidad);
                listaProducto.add(informacion);
                
            }
            
        }catch(IOException error){
            error.printStackTrace();
    }
    return listaProducto;
    }
}
