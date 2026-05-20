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

public class EstudianteDAO {
    
    private String ruta = "estudiantes.txt";
    public void guardar(Estudiante e){
        
        try (BufferedReader br = new BufferedReader(new FileReader(ruta))) {

        String linea;

        while((linea = br.readLine()) != null){

            String[] datos = linea.split(",");
            int existente = Integer.parseInt(datos[0]);

            if(existente == e.getNumControl()){
                JOptionPane.showMessageDialog(null, "ERROR: Estudiante ya existe");
                return;
            }
        }

    } catch (IOException ex) {
        JOptionPane.showMessageDialog(null,"Archivo no encontrado, se creará uno nuevo");
    }

    String resultado = new StringJoiner(",")
        
        .add(String.valueOf(e.getNumControl()))
        .add(e.getNombre())
        .add(e.getCarrera())
        .add(String.valueOf(e.getPromedio()))
        .toString();
    
     try (BufferedWriter bw = new BufferedWriter(new FileWriter(ruta, true))) {
            bw.write(resultado);
            bw.newLine(); // Añade un salto de línea
            System.out.println("Archivo escrito con éxito.");
        } catch (IOException error) {
            System.err.println("Error al escribir en el archivo");
        }
    }
    
    public List<Estudiante> listar(){
        
        List<Estudiante> listaEstudiantes = new ArrayList<>();
        
       try(BufferedReader br = new BufferedReader(new FileReader(ruta))){
           String linea;
           while((linea = br.readLine()) != null){
               
               String[] datos = linea.split(",");
               
               int numControl = Integer.parseInt(datos[0]);
               String nombre = datos[1];
               String carrera = datos[2];
               double promedio = Double.parseDouble(datos[3]);
               
               System.out.println(new java.io.File("estudiantes.txt").getAbsolutePath());
               
               Estudiante informacion = new Estudiante(numControl ,nombre ,carrera ,promedio);
               listaEstudiantes.add(informacion);
           }
       }catch (IOException error){
           error.printStackTrace();
       }
        
        return listaEstudiantes;
        
    }
   
    
}
