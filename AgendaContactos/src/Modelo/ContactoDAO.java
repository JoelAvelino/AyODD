package Modelo;

import java.util.List;
import java.util.ArrayList;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.util.StringJoiner;
import javax.swing.JOptionPane;

public class ContactoDAO {
    
    private String ruta = "contactos.txt";
    
    public void guardar(Contacto c){
        
        try (BufferedReader br = new BufferedReader(new FileReader(ruta))){
            
            String linea;
             while((linea = br.readLine()) != null ){
                 
                 String[] datos = linea.split(",");
                 long existente = Long.parseLong(datos[0]);
                 
                 if(existente == c.getTelefono()){
                     JOptionPane.showMessageDialog(null, "Numero de telefono ya registrado");
                     return;
                     
                 }   
             }
        }
        catch(IOException ex){
            JOptionPane.showMessageDialog(null,"Datos ingresados invalidos");
        }
        
        String resultado = new StringJoiner(",")
                .add(String.valueOf(c.getTelefono()))
                .add(c.getNombre())
                .add(c.getEmail())
                .toString();
        
        try(BufferedWriter bw = new BufferedWriter(new FileWriter(ruta, true))){
            bw.write(resultado);
            bw.newLine();
            System.out.println("Archivo Escrito con exito");
            
        }
        catch(IOException error){
            JOptionPane.showMessageDialog(null,"Error al escribir el archivo");
        }
    }
    
    public List<Contacto> listar(){
 
        List<Contacto> listaContacto = new ArrayList<>();
        
        try(BufferedReader br = new BufferedReader(new FileReader(ruta))){
            String linea;
            while((linea = br.readLine())!= null ){
                String[] datos = linea.split(",");
                
                long telefono = Long.parseLong(datos[0]);
                String nombre = datos[1];
                String email = datos[2];
                
                System.out.println(new java.io.File("contactos.txt").getAbsolutePath());
                Contacto informacion =  new Contacto(nombre, telefono, email);
                listaContacto.add(informacion);
                
            }
            
        }catch(IOException error){
            error.printStackTrace();
        }
        return listaContacto;
    }
    
}