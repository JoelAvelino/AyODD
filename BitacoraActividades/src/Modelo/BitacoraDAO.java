package Modelo;

import java.util.List;
import java.util.ArrayList;
import java.time.LocalDate;
import java.io.IOException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.util.StringJoiner;
import javax.swing.JOptionPane;

public class BitacoraDAO {
    
    private String ruta = "BitacoraActividades.txt";
    
    public void guardar(Bitacora b){
        
        String resultado = new StringJoiner(",")
                .add(String.valueOf(b.getFecha()))
                .add(b.getActividad())
                .toString();
        
        try(BufferedWriter bw = new BufferedWriter(new FileWriter(ruta, true))){
            bw.write(resultado);
            bw.newLine();
            System.out.println("Archivo escrito con éxito");
        }catch(IOException error){
            JOptionPane.showMessageDialog(null, "Error al escribir el archivo");
        }
    }
    
    public List<Bitacora> listar(){
        List<Bitacora> listaBitacora = new ArrayList<>();
        
        try(BufferedReader br = new BufferedReader(new FileReader(ruta))){
            
            String linea;
            while((linea = br.readLine())!= null){
                String datos[] = linea.split(",");
                
                LocalDate fecha = LocalDate.parse(datos[0]);
                String actividad = datos[1];
                
                System.out.println(new java.io.File("BitacoraActividades.txt").getAbsolutePath());
                Bitacora informacion = new Bitacora(fecha, actividad);
                listaBitacora.add(informacion);
                
            }
            
        }catch(IOException error){
            return listaBitacora;
        }
        return listaBitacora;
    }
}
