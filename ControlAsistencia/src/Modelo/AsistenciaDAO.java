package Modelo;

import java.time.LocalDate;
import java.io.BufferedReader;
import java.util.List;
import java.util.ArrayList;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.StringJoiner;
import javax.swing.JOptionPane;

public class AsistenciaDAO {
    
    private String ruta = "Asistencia.txt";
    
    public void guardar(Asistencia a){
        
        try (BufferedReader br = new BufferedReader(new FileReader(ruta))) {

            String linea;

            while((linea = br.readLine()) != null){

                String[] datos = linea.split(",");
                String existente = datos[0];

                if(existente == a.getNombre()){
                    JOptionPane.showMessageDialog(null, "ERROR: Registro ya existe");
                    return;
                }
            }
        
        }catch(IOException ex){
            JOptionPane.showMessageDialog(null,"Archivo no encontrado se creará uno nuevo");
        }
    
    String resultado = new StringJoiner(",")
        
        .add(a.getNombre())
        .add(String.valueOf(a.getFecha()))
        .add(String.valueOf(a.isEstado()))
        .toString();
    
     try (BufferedWriter bw = new BufferedWriter(new FileWriter(ruta, true))) {
            bw.write(resultado);
            bw.newLine(); // Añade un salto de línea
            System.out.println("Archivo escrito con éxito.");
        } catch (IOException error) {
            System.err.println("Error al escribir en el archivo");
        }
    
    }
    
    public List<Asistencia> listar(){
        
        List<Asistencia> listaAsistencia = new ArrayList<>();
        
        try(BufferedReader br = new BufferedReader(new FileReader(ruta))){
           String linea;
           while((linea = br.readLine()) != null){
               
               String[] datos = linea.split(",");
               
               String nombre = datos[0];
               LocalDate fecha = LocalDate.parse(datos[1]);
               boolean estado = Boolean.parseBoolean(datos[2]);
               
               System.out.println(new java.io.File("Asistencia.txt").getAbsolutePath());
               
               Asistencia informacion = new Asistencia(nombre, fecha, estado);
               listaAsistencia.add(informacion);
           }
       }catch (IOException error){
           error.printStackTrace();
       }
        return listaAsistencia;
    }
    
}