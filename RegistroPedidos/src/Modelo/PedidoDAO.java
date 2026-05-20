package Modelo;

import java.io.BufferedReader;
import java.util.List;
import java.util.ArrayList;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.StringJoiner;
import javax.swing.JOptionPane;

public class PedidoDAO {
    
    private String ruta = "Pedido.txt";
    
    public void guardar(Pedido p){
        
        try (BufferedReader br = new BufferedReader(new FileReader(ruta))) {

            String linea;

            while((linea = br.readLine()) != null){

            String[] datos = linea.split(","); 
            
            }
        }catch(IOException ex){
            JOptionPane.showMessageDialog(null,"Archivo no encontrado se creara uno nuevo");
        }
        
        String resultado = new StringJoiner(",")
                .add(p.getCliente())
                .add(p.getProducto())
                .add(String.valueOf(p.getCantidad()))
                .toString();
        
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(ruta, true))) {
            bw.write(resultado);
            bw.newLine(); // Añade un salto de línea
            System.out.println("Archivo escrito con éxito.");
        } catch (IOException error) {
            System.err.println("Error al escribir en el archivo");
        }
        
    }
    
    public List<Pedido> listar(){
        
        List<Pedido> listaPedido = new ArrayList<>();
        
        try(BufferedReader br = new BufferedReader(new FileReader(ruta))){
           String linea;
           while((linea = br.readLine()) != null){
               
               String[] datos = linea.split(",");
               
               String cliente = datos[0];
               String producto = datos[1];
               int cantidad = Integer.parseInt(datos[2]);
               
               System.out.println(new java.io.File("Pedido.txt").getAbsolutePath());
               
               Pedido informacion = new Pedido(cliente, producto, cantidad);
               listaPedido.add(informacion);
           }
       }catch (IOException error){
           error.printStackTrace();
       }
        return listaPedido;
    }
    
}
