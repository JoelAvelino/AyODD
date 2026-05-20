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

public class LibrosDAO {
    
    private String ruta = "libros.txt";
    
    public void guardar(Libro l){
        
        try (BufferedReader br = new BufferedReader(new FileReader(ruta))) {

        String linea;

        while((linea = br.readLine()) != null){

            String[] datos = linea.split(",");
            int existente = Integer.parseInt(datos[0]);

            if(existente == l.getIsbn()){
                JOptionPane.showMessageDialog(null, "ERROR: Libro ya existe");
                return;
            }
        }

    } catch (IOException ex) {
        JOptionPane.showMessageDialog(null,"Archivo no encontrado, se creará uno nuevo");
    }
        
        String resultado = new StringJoiner(",")
                .add(String.valueOf(l.getIsbn()))
                .add(l.getTitulo())
                .add(l.getAutor())
                .toString();
        
        try(BufferedWriter bw = new BufferedWriter(new FileWriter(ruta, true))){
            bw.write(resultado);
            bw.newLine();
            System.out.println("Archivo escrito con éxito");
        }catch(IOException error){
            System.out.println("Error al escribir el archivo");
        }
        
    }
    
    public List<Libro> listar(){
        
        List<Libro> listaLibro = new ArrayList<>();
        
        try(BufferedReader br = new BufferedReader(new FileReader(ruta))){
            String linea;
            while((linea = br.readLine())!= null){
                String datos[] = linea.split(",");
                
                long isbn = Long.parseLong(datos[0]);
                String titulo = datos[1];
                String autor = datos[2];
                
                System.out.println(new java.io.File("Libros.txt").getAbsolutePath());
                Libro informacion = new Libro(isbn, titulo, autor);
                listaLibro.add(informacion);
                
            }
        }catch(IOException error){
            error.printStackTrace();
        }
        return listaLibro;
    }
    
    
    
}
