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

public class CalificacionesDAO {
    
    private String ruta = "calificaciones.txt";
    
    public void guardar(Calificaciones c){
        try(BufferedReader br = new BufferedReader(new FileReader(ruta))){
            String linea;
            
            while((linea = br.readLine())!= null){
                String[] datos = linea.split(",");
                String nombreExistente = datos[0];
                String materiaExistente = datos[1];
                
                if(nombreExistente.equalsIgnoreCase(c.getNombre()) && materiaExistente.equalsIgnoreCase(c.getMateria())){
                    JOptionPane.showMessageDialog(null,"El estudiante ya esta registrado con esta materia");
                    return;
                }
                
            }
            
            
        }catch(IOException ex){
            JOptionPane.showMessageDialog(null, "Archvo no encontrado, se creará uno nuevo");
        }
        
        String resultado = new StringJoiner(",")
                .add(c.getNombre())
                .add(c.getMateria())
                .add(String.valueOf(c.getCalificacion()))
                .toString();
        
        try(BufferedWriter bw = new BufferedWriter(new FileWriter(ruta, true))){
            
            bw.write(resultado);
            bw.newLine();
            System.out.println("Archivo escrito con éxito");
            
        }catch(IOException error){
            System.out.println("Error al escribir el archivo");
        }
        
    }
    
    public List<Calificaciones> listar(){
        
        List<Calificaciones> listaCalificaciones = new ArrayList<>();
        
        try(BufferedReader br = new BufferedReader(new FileReader(ruta))){
            String linea;
            while((linea = br.readLine())!= null){
                
                String[] datos = linea.split(",");
                
                String nombre = datos[0];
                String materia = datos[1];
                double calificacion = Double.parseDouble(datos[2]);
                
                System.out.println(new java.io.File("calificaciones.txt").getAbsolutePath());
                Calificaciones informacion = new Calificaciones(nombre, materia, calificacion);
                listaCalificaciones.add(informacion);
                
            }
        }catch(IOException error){
            error.printStackTrace();
        }
        return listaCalificaciones;
    }
    
}
